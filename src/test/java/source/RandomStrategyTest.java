package source;

import model.Book;
import org.junit.jupiter.api.*;

import java.util.List;

class RandomStrategyTest {
    private RandomSourceStrategy randomSourceStrategy;
    private List<Book> books;

    @BeforeEach
    @DisplayName("Создание объекта RandomSourceStrategy и списка книг")
    void setUp() {
        randomSourceStrategy = new RandomSourceStrategy();
        books = randomSourceStrategy.createCollection(100);
    }

    @Test
    @DisplayName("Проверка на отрицательный размер коллекции")
    void createCollectionTest() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> randomSourceStrategy.createCollection(-1));
    }

    @Test
    @DisplayName("Проверка на пустой список, при передаваемом size = 0")
    void createEmptyCollectionTest() {
        Assertions.assertEquals(0, randomSourceStrategy.createCollection(0).size());
    }

    @Test
    @DisplayName("Книги не null")
    void booksNotNullTest() {
        books.forEach(Assertions::assertNotNull);
    }

    @Test
    @DisplayName("Проверка на соответствие заданного размера")
    void listSizeTest() {
        Assertions.assertEquals(100, books.size());
    }

    @Test
    @DisplayName("Проверка диапазона годов")
    void rangeYearTest(){
        books.forEach(book -> Assertions.assertTrue(1990 <= book.getYear() && book.getYear() <= 2026));
    }
}
