package source;

import model.Book;
import org.junit.jupiter.api.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

class FileStrategyTest {
    private FileSourceStrategy fileSourceStrategy;
    private Path file;

    @BeforeEach
    @DisplayName("Создание объекта FileSourceStrategy")
    void setUp() throws IOException {
        file = Files.createTempFile("test", ".txt");
        Files.write(file, getList());
        this.fileSourceStrategy = new FileSourceStrategy(file);
    }

    @AfterEach
    @DisplayName("Удаление временного файла")
    void tearDown() throws IOException {
        Files.deleteIfExists(file);
    }

    @Test
    @DisplayName("В конструктор передан null вместо Path")
    void nullPathTest() {
        Assertions.assertThrows(NullPointerException.class, () -> new FileSourceStrategy(null));
    }

    @Test
    @DisplayName("Размер коллекции < 0")
    void nullSizeTest(){
        Assertions.assertThrows(IllegalArgumentException.class, () -> fileSourceStrategy.createCollection(-1));
    }

    @Test
    @DisplayName("Файл не найден")
    void wrongPathTest(){
        FileSourceStrategy wrongPath = new FileSourceStrategy(Path.of("wrongPath"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> wrongPath.createCollection(0));
    }

    @Test
    @DisplayName("Вместо файла указана директория")
    void indicatedDirectoryTest() throws IOException {
        Path directory = Files.createTempDirectory("test");
        FileSourceStrategy indicatedDirectory = new FileSourceStrategy(directory);
        Assertions.assertThrows(IllegalArgumentException.class, () -> indicatedDirectory.createCollection(0));
        Files.deleteIfExists(directory);
    }

    @Test
    @DisplayName("Чтение и сохранение валидных книг")
    void readValidBooksTest() {
        List<Book> books = fileSourceStrategy.createCollection(10);
        Assertions.assertEquals(3, books.size());
    }

    @Test
    @DisplayName("Валидные книги соответствуют написанным в файле")
    void validBooksTest() {
        List<Book> books = fileSourceStrategy.createCollection(10);
        Assertions.assertEquals("Title1", books.get(0).getTitle());
        Assertions.assertEquals("First Author", books.get(0).getAuthor());
        Assertions.assertEquals(2000, books.get(0).getYear());

        Assertions.assertEquals("Title2", books.get(1).getTitle());
        Assertions.assertEquals("Second Author", books.get(1).getAuthor());
        Assertions.assertEquals(2005, books.get(1).getYear());

        Assertions.assertEquals("Title4", books.get(2).getTitle());
        Assertions.assertEquals("Fourth Author", books.get(2).getAuthor());
        Assertions.assertEquals(2010, books.get(2).getYear());
    }

    private static List<String> getList() {
        return Arrays.asList("Title1; First Author; 2000",
                "Title2; Second Author; 2005",
                "InvalidLineWithoutSemicolons",
                "Title3; Third Author; not_a_year",
                "Title4; Fourth Author; 2010");
    }
}