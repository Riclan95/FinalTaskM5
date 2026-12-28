package client;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import model.Book;
import source.*;
import java.nio.file.Path;
import exporter.BooksExporter;
import strategy.*;
import booksCounter.MultiThreadCounter;
import strategy.OnlyEvenYearSortDecorator;

public class Client {

    private DataSourceContext context;
    private List<Book> listBooks;

    private final Scanner scanner ;

    public Client() {
        this(new Scanner(System.in));   // для продакшена
    }

    // пакетно-доступный — для тестов
    Client(Scanner scanner) {
        this.scanner = scanner;
    }

    public void run() {
        String choice = "";


            while (!choice.equals("0")) {
                System.out.println("Выберите требуемое действие:\n" +
                        "1. Выбрать источник списка (файл/вручную/рандом)\n" +
                        "2. Сортировать список\n" +
                        "3. Записать список в файл\n"+
                        "4. Количество совпадений по книге в списке\n"+
                        "5. Вывод всписка книг\n"+
                        "0. Выход");
                choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                        changeSource();
                        choice = "";
                        break;
                    case "2":
                        sortListBook();
                        choice = "";
                        break;
                    case "3":
                        exportToFile();
                        choice = "";
                        break;
                    case "4":
                        countBooksInList();
                        choice = "";
                        break;
                    case "5":
                        printBooksInList();
                        choice = "";
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Выбран несуществующий вариант");
                }
            }
    }

    private void changeSource() {
        String choiceSource = "";
        context = new DataSourceContext();
        int count=0;
            while (!choiceSource.equals("0")) {
                System.out.println("Выберите источник:\n" +
                        "1. Файл\n" +
                        "2. Рандом\n" +
                        "3. Вручную\n" +
                        "0. Выход");

                choiceSource = scanner.nextLine().trim();
                switch (choiceSource) {
                    case "1":
                        try {
                            System.out.println("Введите расположение файла");
                            context.setStrategy(new FileSourceStrategy(Path.of(scanner.nextLine().trim())));
                            count = readInt("Введите размер читаемых строк из файла");
                            this.listBooks = context.createCollection(count);
                            System.out.println("Список загружен из файла");
                        }catch (Exception ex){
                            System.out.println("Ошибка загрузки из файла: "+ex.getMessage() );
                        }
                        return;
                    case "2":
                        count = readInt("Введите размер массива");
                        context.setStrategy(new RandomSourceStrategy());
                        this.listBooks = context.createCollection(count);
                        System.out.println("Список сгенерирован");
                        return;
                    case "3":
                        count = readInt("Введите размер массива");
                        context.setStrategy(new ConsoleSourceStrategy());
                        this.listBooks = context.createCollection(count);
                        System.out.println("Список введен вручную");
                        return;
                    case "0":
                        return;
                    default:
                        System.out.println("Выбран несуществующий вариант");
                }
        }
    }

    private void exportToFile(){

        if (listBooks == null || listBooks.isEmpty()) {
            System.out.println("Сначала выберите источник списка (пункт 1)");
            return;
        }
        BooksExporter booksExporter = new BooksExporter(scanner);
        if(booksExporter.export(this.listBooks)){
            System.out.println("Файл успешно сохранен");
        }
    }


    private void sortListBook() {
        if (listBooks == null || listBooks.isEmpty()) {
            System.out.println("Сначала выберите источник списка (пункт 1)");
            return;
        }
        System.out.println("Выберите способ сортировки:\n" +
                "1. Пузырьковая сортировка\n" +
                "2. Сортировка вставками\n" +
                "3. Сортировка слиянием\n" +
                "4. Сортировка по чётным годам\n" +
                "0. Выход");
        int choice = readInt("Ваш выбор:");
        if (choice == 0) {
            return;
        }

        SortStrategy sort;
        if (choice == 4) {
            SortStrategy base = chooseAlgorithm();
            if (base == null) {
                return;
            }
            sort = new OnlyEvenYearSortDecorator(base);
        } else {
            Comparator<Book> comparator = getComparator();
            sort = switch (choice) {
                case 1 -> new BubbleSort(comparator);
                case 2 -> new InsertionSort(comparator);
                case 3 -> new MergeSort(comparator);
                default -> null;
            };
            if (sort == null) {
                System.out.println("Выбран несуществующий вариант");
                return;
            }
        }

        listBooks = sort.sort(listBooks);
        System.out.println("Список отсортирован");
    }

    // выбор базового алгоритма без компаратора — для декоратора
    private SortStrategy chooseAlgorithm() {
        System.out.println("Выберите алгоритм сортировки:\n" +
                "1. Пузырьковая сортировка\n" +
                "2. Сортировка вставками\n" +
                "3. Сортировка слиянием\n" +
                "0. Выход");
        int choice = readInt("Ваш выбор:");
        return switch (choice) {
            case 1 -> new BubbleSort();
            case 2 -> new InsertionSort();
            case 3 -> new MergeSort();
            case 0 -> null;
            default -> { System.out.println("Выбран несуществующий вариант"); yield null; }
        };
    }

    private Comparator<Book> getComparator() {
        while (true) {
            System.out.println("Выберите компаратор для сортировки:\n" +
                    "1. Сортировка по году\n" +
                    "2. Сортировка по названию\n" +
                    "3. Сортировка по автору\n" +
                    "0. Назад");
            int choice = readInt("Ваш выбор:");
            switch (choice) {
                case 1: System.out.println("Выбран компаратор по году"); return new YearComparator();
                case 2: System.out.println("Выбран компаратор по названию"); return new TitleComparator();
                case 3: System.out.println("Выбран компаратор по автору"); return new AuthorComparator();
                case 0: return null;
                default: System.out.println("Выбран несуществующий вариант");
            }
        }
    }

    private void countBooksInList(){
        if (listBooks == null || listBooks.isEmpty()) {
            System.out.println("Сначала выберите источник списка (пункт 1)");
            return;
        }
        var book = createBook();
        MultiThreadCounter counter = new MultiThreadCounter(book,listBooks);
        System.out.println("Количество книг с указанными данными: " + counter.count());
    }

    private Book createBook() {
        while (true) {
            System.out.println("Название книги: ");
            String title = scanner.nextLine();

            System.out.println("Автор: ");
            String author = scanner.nextLine();

            int year = readInt("Год издания: ");

            try {
                return new Book.BookBuilder()
                        .title(title)
                        .author(author)
                        .year(year)
                        .build();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() != null
                        ? e.getMessage()
                        : "Некорректные данные. Попробуйте ещё раз.");
            }
        }
    }

    private void printBooksInList(){
        if (listBooks == null || listBooks.isEmpty()) {
            System.out.println("Сначала выберите источник списка (пункт 1)");
            return;
        }

        System.out.println("Список книг (" + listBooks.size() + " шт.):");
        int i = 1;
        for (Book book : listBooks) {
            System.out.printf("%d. %s — %s, %d г.%n",
                    i++, book.getTitle(), book.getAuthor(), book.getYear());
        }
    }



    // чтение числа с повтором при ошибке
    private int readInt(String prompt) {
        while (true) {
            System.out.println(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Нужно целое число, попробуйте ещё раз");
            }
        }
    }
}
