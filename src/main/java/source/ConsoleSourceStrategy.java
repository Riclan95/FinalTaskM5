package source;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import customList.CustomBookList;
import model.Book;

/**
 * Стратегия ручного ввода списка книг через консоль
 * <p>
 * Запрашивает у пользователя название, автора и год издания каждой книги.
 * Некорректные данные вызывают повторный запрос ввода данных.
 */
public class ConsoleSourceStrategy implements DataSourceStrategy {
    private final Scanner scanner;

    public ConsoleSourceStrategy() {
        this.scanner = new Scanner(System.in);
    }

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
            throw new IllegalArgumentException("Размер списка не может быть отрицательным.");
        }

        return IntStream.range(0, size)
                .mapToObj(this::createBook)
                .collect(Collectors.toCollection(CustomBookList::new));
    }

    private Book createBook(int bookNumber) {
        while (true) {
            try {
                System.out.println("Книга № " + (bookNumber + 1) + "\nНазвание: ");
                String title = scanner.nextLine();

                System.out.println("Автор: ");
                String author = scanner.nextLine();

                System.out.print("Год издания: ");
                int year = Integer.parseInt(scanner.nextLine().trim());

                return new Book.BookBuilder()
                        .title(title)
                        .author(author)
                        .year(year)
                        .build();

            } catch (NumberFormatException e) {
                System.out.println("Некорректный формат года. Попробуйте ещё раз.");
            } catch (IllegalArgumentException e) {
                var error = "Строка " + (bookNumber + 1) + ": ";
                if (e.getMessage() == null) {
                    error += "Некорректные данные. Попробуйте ещё раз.";
                } else {
                    error += e.getMessage();
                }
                System.out.println(error);
            }
        }
    }
}
