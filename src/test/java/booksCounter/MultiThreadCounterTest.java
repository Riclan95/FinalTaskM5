package booksCounter;

import model.Book;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class MultiThreadCounterTest {
    private MultiThreadCounter multiThreadCounter;

    @BeforeEach
    public void setUp() {
        multiThreadCounter = new MultiThreadCounter(createBook(), createBooks());
    }

    @Test
    @DisplayName("null книга в конструкторе")
    void nullBookConstructor() {
        Assertions.assertThrows(NullPointerException.class, () -> new MultiThreadCounter(null, createBooks()));
    }

    @Test
    @DisplayName("null книга в конструкторе")
    void nullListConstructor() {
        Assertions.assertThrows(NullPointerException.class, () -> new MultiThreadCounter(createBook(), null));
    }

    @Test
    @DisplayName("null книга в конструкторе")
    void blankListConstructor() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new MultiThreadCounter(createBook(), new ArrayList<Book>()));
    }

    @Test
    @DisplayName("Подсчет совпадений")
    void countEqualsBooks() {
        Assertions.assertEquals(3, multiThreadCounter.count());
    }
    @Test
    @DisplayName("Нет совпадений")
    void nonMatchBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book.BookBuilder()
                .title("Title1")
                .author("Author")
                .year(2000)
                .build());
        multiThreadCounter = new MultiThreadCounter(createBook(), books);
        Assertions.assertEquals(0, multiThreadCounter.count());
    }

    private Book createBook() {
        return new Book.BookBuilder()
                .title("Title")
                .author("Author")
                .year(2000)
                .build();
    }

    @DisplayName("Список из 13 элементов, 3 из которых одинаковые")
    private List<Book> createBooks() {
        List<Book> books = new ArrayList<>();
        books.add(createBook());
        books.add(new Book.BookBuilder()
                .title("Title1")
                .author("Author")
                .year(2000)
                .build());
        books.add(new Book.BookBuilder()
                .title("Title")
                .author("Author ")
                .year(2000)
                .build());
        books.add(new Book.BookBuilder()
                .title("Title")
                .author("Author")
                .year(2001)
                .build());
        books.add(new Book.BookBuilder()
                .title("Title4")
                .author("Author")
                .year(2000)
                .build());
        books.add(new Book.BookBuilder()
                .title("Title")
                .author("AuthorA")
                .year(2015)
                .build());
        books.add(createBook());
        books.add(new Book.BookBuilder()
                .title("Titles")
                .author("Author")
                .year(2000)
                .build());
        books.add(new Book.BookBuilder()
                .title("Title")
                .author("AuthorB")
                .year(2000)
                .build());
        books.add(new Book.BookBuilder()
                .title("Title")
                .author("Author")
                .year(1900)
                .build());
        books.add(createBook());
        books.add(new Book.BookBuilder()
                .title("TitleA")
                .author("Author")
                .year(2000)
                .build());
        books.add(new Book.BookBuilder()
                .title("TitleB")
                .author("Author")
                .year(2000)
                .build());

        return books;
    }
}