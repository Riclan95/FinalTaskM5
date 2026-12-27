package customList;

import model.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class CustomBookListTest {
    private CustomBookList customBookList;

    @BeforeEach
    @DisplayName("Создание кастомного списка")
    void setUp() {
        customBookList = new CustomBookList();
        Assertions.assertNotNull(customBookList);
    }

    @Test
    @DisplayName("Проверка добавления объекта Book")
    void addTest(){
        Book book = new Book.BookBuilder()
                .title("Title")
                .author("Author")
                .year(2000)
                .build();
        Assertions.assertTrue(customBookList.add(book));
        Assertions.assertEquals(book,customBookList.get(0));
        Assertions.assertSame(book,customBookList.get(0));
    }

    @Test
    @DisplayName("Проверка размера списка")
    void sizeTest(){
        Assertions.assertEquals(0, customBookList.size());
        customBookList.add(new Book.BookBuilder().build());
        Assertions.assertEquals(1, customBookList.size());
        customBookList.remove(0);
        Assertions.assertEquals(0, customBookList.size());
    }

    @Test
    @DisplayName("Проверка получения объекта Book из списка")
    void getBookTest(){
        Book book = new Book.BookBuilder().build();
        customBookList.add(book);
        Assertions.assertSame(book, customBookList.get(0));
    }

    @Test
    @DisplayName("Проверка получения объекта по невалидному индексу")
    void getBookTest2(){
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> customBookList.get(0));
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> customBookList.get(-1));
    }

    @Test
    @DisplayName("Удаление объекта из списка")
    void removeTest(){
        Book book = new Book.BookBuilder().build();
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> customBookList.remove(0));
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> customBookList.remove(-1));
        customBookList.add(book);
        Assertions.assertEquals(book,customBookList.remove(0));
    }

    @Test
    @DisplayName("Проверка на расширение внутреннего массива")
    void resizeTest(){
        for (int i = 0; i < 20; i++) {
            Book book = new Book.BookBuilder().build();
            customBookList.add(book);
        }
        Assertions.assertEquals(20, customBookList.size());
        Assertions.assertNotNull(customBookList.get(19));
    }
}
