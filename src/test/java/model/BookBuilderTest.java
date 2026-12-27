package model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

public class BookBuilderTest {
    private Book.BookBuilder bookBuilder;

    @BeforeEach
    @DisplayName("Создание Book.BookBuilder")
    public void createBookBuilder() {
        bookBuilder = new Book.BookBuilder();
        Assertions.assertNotNull(bookBuilder);
    }

    @Test
    @DisplayName("Создание Book")
    public void createBook() {
        Book book = bookBuilder.build();
        Assertions.assertNotNull(book);
        Assertions.assertEquals("Untitled", book.getTitle());
        Assertions.assertEquals("Unknown author", book.getAuthor());
        Assertions.assertEquals(0, book.getYear());
    }

    @Test
    @DisplayName("Проверка на корректность названия")
    public void titleTest() {
        Assertions.assertNotNull(bookBuilder.build());
        bookBuilder.title("title");
        Assertions.assertEquals("title", bookBuilder.build().getTitle());
        Assertions.assertThrows(IllegalArgumentException.class, () -> bookBuilder.title(null));
        Assertions.assertThrows(IllegalArgumentException.class, () -> bookBuilder.title(""));
    }

    @Test
    @DisplayName("Проверка на корректность имени автора")
    public void authorTest() {
        bookBuilder.author("Author-Автор Ёё.");
        Assertions.assertEquals("Author-Автор Ёё.", bookBuilder.build().getAuthor());
        Assertions.assertThrows(IllegalArgumentException.class, () -> bookBuilder.author(null));
        Assertions.assertThrows(IllegalArgumentException.class, () -> bookBuilder.author(""));
        Assertions.assertThrows(IllegalArgumentException.class, () -> bookBuilder.author("?"));
    }

    @Test
    @DisplayName("Проверка на корректность года")
    public void yearTest() {
        bookBuilder.year(2018);
        Assertions.assertEquals(2018, bookBuilder.build().getYear());
        Assertions.assertThrows(IllegalArgumentException.class, () -> bookBuilder.year(-1));
        Assertions.assertThrows(IllegalArgumentException.class, () -> bookBuilder.year(LocalDateTime.now().getYear()+1));
    }
}
