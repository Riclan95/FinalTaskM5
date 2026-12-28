package client;
import java.util.List;
import java.util.Scanner;
import model.Book;
import source.*;
import java.nio.file.Path;
import exporter.BooksExporter;
import strategy.BubbleSort;
import strategy.InsertionSort;
import strategy.MergeSort;
import strategy.SortStrategy;
import booksCounter.MultiThreadCounter;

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
                        System.out.println("Введите расположение файла");
                        context.setStrategy(new FileSourceStrategy(Path.of(scanner.nextLine().trim())));
                        count= readInt("Введите размер читаемых строк из файла");
                        this.listBooks = context.createCollection(count);
                        System.out.println("Список загружен из файла");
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
        String choiceSort = "";
        SortStrategy sort;
            while (!choiceSort.equals("0")) {
                System.out.println("Выберите способ сортировки:\n" +
                        "1. Пузырьковая сортировка\n" +
                        "2. Сортировка вставками\n" +
                        "3. Сортировка слиянием\n" +
                        "0. Выход");
                choiceSort = scanner.nextLine().trim();
                switch (choiceSort) {
                    case "1":
                        sort = new BubbleSort();
                        this.listBooks = sort.sort(this.listBooks);
                        System.out.println("Список отсортирован");
                        return;
                    case "2":
                        sort = new InsertionSort();
                        this.listBooks = sort.sort(this.listBooks);
                        System.out.println("Список отсортирован");
                        return;
                    case "3":
                        sort = new MergeSort();
                        this.listBooks = sort.sort(this.listBooks);
                        System.out.println("Список отсортирован");
                        return;
                    case "0":
                        return;
                    default:
                        System.out.println("Выбран несуществующий вариант");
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
        System.out.println(counter.count());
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
