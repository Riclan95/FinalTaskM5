package source;

import model.Book;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.util.Scanner;

class ConsoleStrategyTest {
    private ConsoleSourceStrategy consoleSourceStrategy;
    private Scanner scanner;

    @BeforeEach
    void setup() {
        scanner = new Scanner(new ByteArrayInputStream(booksData().getBytes()));
        consoleSourceStrategy = new ConsoleSourceStrategy(scanner);
    }

    private String booksData(){
        return "Title1\nFirst Author\n2000";
    }

    @Test
    @DisplayName("Проверка на отрицательный размер")
    void listSizeTest(){
        Assertions.assertThrows(IllegalArgumentException.class, () -> consoleSourceStrategy.createCollection(-1));
    }

    @Test
    @DisplayName("Проверка полученной книги на соответствие введённым данным")
    void controlBookTest(){
        Book book = consoleSourceStrategy.createCollection(1).get(0);
        Book book1 = new Book.BookBuilder().title("Title1").author("First Author").year(2000).build();
        Assertions.assertEquals(book1, book);
    }

    @Test
    @DisplayName("Повторный ввод при невалидном значении года")
    void repeatCreateBookTest1(){
        invalidYearTest();

        Book book = consoleSourceStrategy.createCollection(1).get(0);
        Book book1 = new Book.BookBuilder().title("Title1").author("First Author").year(2000).build();
        Assertions.assertEquals(book1, book);
    }

    private void invalidYearTest() {
        scanner = new Scanner(new ByteArrayInputStream(invalidYear().getBytes()));
        consoleSourceStrategy = new ConsoleSourceStrategy(scanner);
    }

    private String invalidYear(){
        return "Title1\nFirst Author\nwrong_year\nTitle1\nFirst Author\n2000";
    }

    @Test
    @DisplayName("Повторный ввод при невалидном имени автора")
    void repeatCreateBookTest2(){
        invalidAuthorTest();

        Book book = consoleSourceStrategy.createCollection(1).get(0);
        Book book1 = new Book.BookBuilder().title("Title1").author("First Author").year(2000).build();
        Assertions.assertEquals(book1, book);
    }

    private void invalidAuthorTest() {
        scanner = new Scanner(new ByteArrayInputStream(invalidAuthor().getBytes()));
        consoleSourceStrategy = new ConsoleSourceStrategy(scanner);
    }

    private String invalidAuthor(){
        return "Title1\nFirst Author1\n2000\nTitle1\nFirst Author\n2000";
    }
}
