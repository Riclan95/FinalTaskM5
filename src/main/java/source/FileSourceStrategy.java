package source;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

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
