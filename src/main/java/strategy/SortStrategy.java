package strategy;

import model.Book;

import java.util.Comparator;
import java.util.List;

public abstract class SortStrategy {
    protected Comparator<Book> comparator;
    public abstract List<Book> sort(List<Book> books);
}
