package strategy;

import model.Book;

import java.util.Comparator;
import java.util.List;

public abstract class SortStrategy {
    protected Comparator<Book> comparator = new YearComparator();
    public abstract List<Book> sort(List<Book> books);

    public void setComparator(Comparator<Book> comparator) {
        if (comparator != null) {
            this.comparator = comparator;
        }
    }
}
