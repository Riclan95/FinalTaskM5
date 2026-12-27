package source;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import customList.CustomBookList;
import model.Book;

/**
 * Стратегия загрузки списка книг из файла
 * <p>
 * Каждая строка файла должна содержать название, автора и год издания книги,
 * разделённые точкой с запятой. 
 * <p>
 * Содержимое проверяется на корректность: название и автор не должны быть пустыми, год издания должен быть положительным числом.
 * Некорректные данные вызывают исключение с указанием номера строки и причины ошибки.
 */
public class FileSourceStrategy implements DataSourceStrategy {
    private final Path filePath;

    public FileSourceStrategy(Path filePath) {
        if (filePath == null) {
            throw new NullPointerException("null filePath");
        }
        this.filePath = filePath;
    }

    @Override
    public String getName() {
        return "Загрузка из файла";
    }

    @Override
    public List<Book> createCollection(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Размер списка не может быть отрицательным");
        }
        if (!Files.exists(filePath)) {
            throw new IllegalArgumentException("Файл не найден");
        }
        if (!Files.isRegularFile(filePath)) {
            throw new IllegalArgumentException("Указанный путь не является файлом");
        }

        List<String> lines;
        try {
            lines = Files.readAllLines(filePath);
        } catch (IOException e) {
            throw new UncheckedIOException("Не удалось прочитать файл. ", e);
        }

        size = Math.min(size, lines.size());

        return IntStream.range(0, size)
                .mapToObj(index -> createBook(lines.get(index), index))
                .flatMap(Optional::stream)
                .collect(Collectors.toCollection(CustomBookList::new));
    }

    private Optional<Book> createBook(String bookData, int index) {
        String[] fields = bookData.split(";");
        if (fields.length < 3) {
            System.err.println("Строка " + index + " не прочитана. Проверьте наличие всех \";\"");
            return Optional.empty();
        }
        try {
            Book book = new Book.BookBuilder()
                    .title(fields[0].trim())
                    .author(fields[1].trim())
                    .year(Integer.parseInt(fields[2].trim()))
                    .build();
            return Optional.of(book);
        } catch (NumberFormatException e) {
            System.err.println("Строка " + index + " не прочитана. Указан некорректный год");
            return Optional.empty();
        } catch (IllegalArgumentException e) {
            System.err.println("Строка "+ index + " не прочитана. " + e.getMessage());
            return Optional.empty();
        }
    }
    private List<Book> createCollectionOld(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Размер списка не может быть отрицательным");
        }
        if (!Files.exists(filePath)) {
            throw new IllegalArgumentException("Файл не найден");
        }
        if (!Files.isRegularFile(filePath)) {
            throw new IllegalArgumentException("Указанный путь не является файлом");
        }

        List<Book> books = new ArrayList<>(size);

        try {
            List<String> lines = Files.readAllLines(filePath);

            for (int i = 0; i < lines.size(); i++) {
                if (books.size() == size) {
                    break;
                }

                String line = lines.get(i);
                if (line.isBlank()) {
                    continue;
                }

                var book = parseStringToBook(line, i);
                books.add(book);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Не удалось прочитать файл.", e);
        } catch (Exception e) {
            throw e;
        }

        return books;
    }

    private Book parseStringToBook(String line, int lineNumber) {
        try {
            String[] fields = line.split(";");
            if (fields.length != 3) {
                throw new IllegalArgumentException("Неверный формат данных");
            }

            String title = fields[0].trim();
            String author = fields[1].trim();
            int year = Integer.parseInt(fields[2].trim());

            Book book = new Book.BookBuilder()
                    .title(title)
                    .author(author)
                    .year(year)
                    .build();
            return book;
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Некорректный формат года в строке " + lineNumber);
        } catch (IllegalArgumentException e) {
            var error = "Строка " + lineNumber + ": ";
            if (e.getMessage() == null) {
                error += "Некорректные данные. Попробуйте ещё раз.";
            } else {
                error += e.getMessage();
            }
            throw new IllegalArgumentException(error);
        }
    }
}
