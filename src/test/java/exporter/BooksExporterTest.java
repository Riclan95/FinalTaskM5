package exporter;

import model.Book;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;

class BooksExporterTest {

    @TempDir
    Path tempDir;

    private String originalUserHome;

    @BeforeEach
    void saveUserHome() {
        originalUserHome = System.getProperty("user.home");
    }

    @AfterEach
    void restoreUserHome() {
        System.setProperty("user.home", originalUserHome);
    }

    private Scanner scannerWithLine(String line) {
        return new Scanner(line + System.lineSeparator());
    }
    
    @Test
    void exportEmptyList() {
        BooksExporter exporter = new BooksExporter(scannerWithLine(""));
        
        IllegalArgumentException e = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> exporter.export(List.of())
        );

        Assertions.assertEquals("Нельзя экспортировать пустой список", e.getMessage());
    }

    @Test
    void exportToPathWithoutTxt() throws Exception {
        Path targetWithoutExt = tempDir.resolve("books");
        Path expectedFile = tempDir.resolve("books.txt");

        List<Book> books = List.of(
                new Book.BookBuilder()
                        .title("The Postman Always Rings Twice")
                        .author("James Mallahan Cain")
                        .year(1934)
                        .build(),
                new Book.BookBuilder()
                        .title("Fahrenheit 451")
                        .author("Ray Bradbury")
                        .year(1953)
                        .build()
        );

        BooksExporter exporter = new BooksExporter(
                scannerWithLine(targetWithoutExt.toString())
        );

        boolean result = exporter.export(books);

        Assertions.assertTrue(result);
        Assertions.assertTrue(Files.exists(expectedFile));
        Assertions.assertEquals(
                List.of(
                        "\"The Postman Always Rings Twice\", James Mallahan Cain, 1934 year",
                        "\"Fahrenheit 451\", Ray Bradbury, 1953 year"
                ),
                Files.readAllLines(expectedFile, StandardCharsets.UTF_8)
        );
    }

    @Test
    void exportToPathWithTxt() throws Exception {
        Path expectedFile = tempDir.resolve("books.txt");
        List<Book> books = List.of(new Book.BookBuilder()
                .title("The Postman Always Rings Twice")
                .author("James Mallahan Cain")
                .year(1934)
                .build());

        BooksExporter exporter = new BooksExporter(
                scannerWithLine(expectedFile.toString())
        );

        Assertions.assertTrue(exporter.export(books));
        Assertions.assertTrue(Files.exists(expectedFile));
        Assertions.assertFalse(Files.exists(tempDir.resolve("books.txt.txt")));
    }

    @Test
    void exportToDefaultPath() throws Exception {
        System.setProperty("user.home", tempDir.toString());

        List<Book> books = List.of(new Book.BookBuilder()
                .title("The Postman Always Rings Twice")
                .author("James Mallahan Cain")
                .year(1934)
                .build());

        BooksExporter exporter = new BooksExporter(scannerWithLine(""));

        Assertions.assertTrue(exporter.export(books));

        List<Path> exportedFiles;
        try (Stream<Path> files = Files.list(tempDir)) {
            exportedFiles = files.filter(Files::isRegularFile).toList();
        }
        Assertions.assertEquals(1, exportedFiles.size());

        Path exported = exportedFiles.get(0);
        String fileName = exported.getFileName().toString();

        Assertions.assertTrue(fileName.startsWith("export_"));
        Assertions.assertTrue(fileName.endsWith(".txt"));

        Assertions.assertEquals(
                List.of("\"The Postman Always Rings Twice\", James Mallahan Cain, 1934 year"),
                Files.readAllLines(exported, StandardCharsets.UTF_8)
        );
    }

    @Test
    void exportToPathWithWrongLetter() {
        BooksExporter exporter = new BooksExporter(
                scannerWithLine("bad\u0000name.txt")
        );

        IllegalArgumentException e = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> exporter.export(List.of(new Book.BookBuilder()
                        .title("The Postman Always Rings Twice")
                        .author("James Mallahan Cain")
                        .year(1934)
                        .build()))
        );

        Assertions.assertEquals("Недопустимый символ в названии файла", e.getMessage());
    }

    @Test
    void exportToNonExistingDirectory() {
        Path target = tempDir.resolve("missing").resolve("books.txt");

        BooksExporter exporter = new BooksExporter(
                scannerWithLine(target.toString())
        );

        UncheckedIOException e = Assertions.assertThrows(
                UncheckedIOException.class,
                () -> exporter.export(List.of(new Book.BookBuilder()
                        .title("The Postman Always Rings Twice")
                        .author("James Mallahan Cain")
                        .year(1934)
                        .build()))
        );

        Assertions.assertEquals(
                "Не удалось найти указанный путь к папке или файлу",
                e.getMessage()
        );
    }
}