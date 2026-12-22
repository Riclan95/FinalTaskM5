package source;

import java.util.List;

import model.Book;

/**
 * Контекст для работы со стратегиями формирования списка книг.
 * <p>
 * Позволяет выбирать стратегию сбора данных и делегирует ей
 * создание списка книг.
 */
public class DataSourceContext {
    private DataSourceStrategy strategy;

    public DataSourceContext() {
        this(new RandomSourceStrategy());
    }

    public DataSourceContext(DataSourceStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(DataSourceStrategy strategy) {
        this.strategy = strategy;
    }

    public List<Book> createCollection(int size) {
        return strategy.createCollection(size);
    }
}
