package client;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayInputStream;
import java.util.Scanner;
import java.lang.reflect.Method;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ClientTest {

    private Client client;

    @BeforeEach
    void setUp() {
        client = new Client();
    }

    private int callReadInt(String input) throws Exception {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        // Scanner создаётся в конструкторе, поэтому для чистоты
        // лучше пересоздавать Client уже после подмены ввода (см. ниже)
        Method m = Client.class.getDeclaredMethod("readInt", String.class);
        m.setAccessible(true);
        return (int) m.invoke(client, "Введите число");
    }

    @Test
    void readsValidInt() throws Exception {
        System.setIn(new ByteArrayInputStream("42\n".getBytes()));
        client = new Client();
        assertEquals(42, callReadInt("Введите число"));
    }

    @Test
    void repeatsOnNonNumericInput() throws Exception {
        // «abc» отбрасывается, вторая строка принимается
        System.setIn(new ByteArrayInputStream("abc\n7\n".getBytes()));
        client = new Client();
        assertEquals(7, callReadInt("Введите число"));
    }

    @Test
    void trimsSpaces() throws Exception {
        System.setIn(new ByteArrayInputStream("  5  \n".getBytes()));
        client = new Client();
        assertEquals(5, callReadInt("Введите число"));
    }
}
