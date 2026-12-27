package exporter;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AccessDeniedException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import model.Book;

/**
 *
 * 
 */
public class BooksExporter {
    private Scanner scanner;
    
    public BooksExporter(Scanner scanner){
        this.scanner = scanner;
    }
    
    public boolean export(List<Book> books) {
        while (true) {
            try {
                System.out.println("Введите путь для экспорта или нажмите Enter для применения настроек по умолчанию\n"
                        + "(по умолчанию: " + getDefaultPath().toString() + "):");
                String line = scanner.nextLine();
                
                Path filePath = line.isEmpty() 
                        ? getDefaultPath() 
                        : Paths.get(line.toLowerCase().endsWith(".txt") 
                                ? line.trim()
                                : line.trim().concat(".txt"));
                System.out.println("File will be saved to " + filePath);
                //      \ / : * ? " < > |
                
                List<String> booksInfo = new ArrayList();
                books.forEach(b -> booksInfo.add(
                        String.join(", ",
                                "\"" + b.getTitle() + "\"",
                                b.getAuthor(),
                                Integer.toString(b.getYear()) + " year")));
                Path success = Files.write(filePath, booksInfo, StandardCharsets.UTF_8);
                System.out.println(success);
                return true;
            } catch (NoSuchFileException e) {
                throw new UncheckedIOException("Не удалось найти указанный путь к папке или файлу", e);
            } catch (AccessDeniedException e) {
                throw new UncheckedIOException("Не удалось получить доступ к папке или файлу", e);
            } catch (InvalidPathException e) {
                throw new IllegalArgumentException("Недопустимый символ в названии файла", e);
            } catch (IOException ex) {
                System.getLogger(BooksExporter.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                break;
            } 
        }
        return false;
    }
    
    private String getDefaultFileName() {
        return "export" +
                LocalDateTime.now()
                        .format(DateTimeFormatter.ofPattern(" dd-MM-YYYY HH-mm-ss")) +
                ".txt";
    }
    
    private Path getDefaultPath() {
        return Paths.get(System.getProperty("user.home"), getDefaultFileName());
    }
}
