package strategy;

import java.awt.print.Book;
import java.util.List;

public interface SortStrategy {
    List<Book> sort(List<Book> books);
}
