package source;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Book;

/**
 * Стратегия ручного ввода списка книг через консоль
 * <p>
 * Запрашивает у пользователя название, автора и год издания каждой книги.
 * Некорректные данные вызывают повторный запрос ввода данных.
 */
public class ConsoleSourceStrategy implements DataSourceStrategy {
    private final Scanner scanner;

    public ConsoleSourceStrategy(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public String getName() {
        return "Ручной ввод данных";
    }

    @Override
    public List<Book> createCollection(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Размер списка не может быть отрицательным");
        }

        List<Book> books = new ArrayList<>(size);

        for (int i = 0; i < size; i++) {
            System.out.println("\nКнига №" + (i + 1));

            while (true) {
                try {
                    System.out.print("Название: ");
                    String title = scanner.nextLine();

                    System.out.print("Автор: ");
                    String author = scanner.nextLine();
                    int year = Integer.parseInt(scanner.nextLine().trim());

                    Book book = new Book.BookBuilder()
                        .title(title)
                        .author(author)
                        .year(year)
                        .build();

                    books.add(book);
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println("Некорректные данные. Попробуйте ещё раз.");
                }
            }
        }

        return books;
    }
}
