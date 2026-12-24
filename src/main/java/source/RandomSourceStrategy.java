package source;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import customList.CustomBookList;
import model.Book;

/**
 * Стратегия случайной генерации списка книг
 * <p>
 * Формирует книги со случайными названиями, авторами и годами издания.
 */
public class RandomSourceStrategy implements DataSourceStrategy {
    private static final String[] TITLES = {
            "Чистый код",
            "Чистая архитектура",
            "Совершенный код",
            "Рефакторинг",
            "Паттерны проектирования",
            "Java. Эффективное программирование",
            "Искусство программирования",
            "Алгоритмы. Построение и анализ",
            "Программист-прагматик",
            "Мифический человеко-месяц"
    };
    private static final String[] AUTHORS = {
            "Роберт Мартин",
            "Мартин Фаулер",
            "Джошуа Блох",
            "Эрих Гамма",
            "Ральф Джонсон",
            "Стив Макконнелл",
            "Дональд Кнут",
            "Эрик Эванс",
            "Кент Бек",
            "Фредерик Брукс"
    };

    private static final int MIN_YEAR = 1990;
    private static final int MAX_YEAR = 2026;

    private final Random random = new Random();

    @Override
    public String getName() {
        return "Случайная генерация данных";
    }

    @Override
    public List<Book> createCollection(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Размер коллекции не может быть отрицательным");
        }
        return IntStream.range(0, size)
                .mapToObj(i -> new Book.BookBuilder()
                        .title(getRandomTitle())
                        .author(getRandomAuthor())
                        .year(getRandomYear())
                        .build())
                .collect(Collectors.toCollection(CustomBookList::new));
    }

    private String getRandomAuthor() {
        return AUTHORS[random.nextInt(AUTHORS.length)];
    }

    private String getRandomTitle() {
        return TITLES[random.nextInt(TITLES.length)];
    }

    private int getRandomYear() {
        return random.nextInt(MIN_YEAR, MAX_YEAR + 1);
    }
}
