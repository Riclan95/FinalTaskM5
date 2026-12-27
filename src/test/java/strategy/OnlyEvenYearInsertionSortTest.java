package strategy;

import junit.framework.TestCase;
import model.Book;
import org.junit.jupiter.api.Assertions;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class OnlyEvenYearInsertionSortTest extends TestCase {

    public void testSort() {
        Book book1 = new Book.BookBuilder()
                .title("The Postman Always Rings Twice")
                .author("James Mallahan Cain")
                .year(1934)
                .build();

        Book book2 = new Book.BookBuilder()
                .title("Bible")
                .build();

        Book book3 = new Book.BookBuilder()
                .title("Fahrenheit 451")
                .author("Ray Bradbury")
                .year(1953)
                .build();

        Book book4 = new Book.BookBuilder()
                .title("Martin Eden")
                .year(1909)
                .author("Jack London")
                .build();

        Book book5 = new Book.BookBuilder()
                .title("Война и мир")
                .author("Лев Николаевич Толстой")
                .year(1869)
                .build();

        Book book6 = new Book.BookBuilder()
                .title("Mary Poppins")
                .author("Pamela Lyndon Travers")
                .year(1934)
                .build();

        Book book7 = new Book.BookBuilder()
                .title("Murder on the Orient Express")
                .author("Agatha Christie")
                .year(1934)
                .build();

        Book book8 = null;

        List<Book> expected = Arrays.asList(book8, book2, book3, book4, book5, book7, book1, book6);
        List<Book> actual = new OnlyEvenYearSortDecorator(new InsertionSort()).sort(Arrays.asList(book1, book2, book3, book4, book5, book6, book7, book8));
        Assertions.assertEquals(expected, actual);

        List<Book> nullListExpected = Collections.emptyList();
        List<Book> nullListActual = new OnlyEvenYearSortDecorator(new InsertionSort()).sort(null);
        Assertions.assertEquals(nullListExpected, nullListActual);

        List<Book> emptyListExpected = Collections.emptyList();
        List<Book> emptyListActual = new OnlyEvenYearSortDecorator(new InsertionSort()).sort(Collections.emptyList());
        Assertions.assertEquals(emptyListExpected, emptyListActual);
    }
}