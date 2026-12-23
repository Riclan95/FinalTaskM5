package strategy;

import model.Book;

import java.util.Comparator;
import java.util.Objects;

public class AuthorComparator implements Comparator<Book> {

    @Override
    public int compare(Book b1, Book b2) {
        if (b1 == b2) {
            return 0;
        }
        if (b1 == null) {
            return -1;
        }
        if (b2 == null) {
            return 1;
        }

        int result = Objects.compare(b1.getAuthor(), b2.getAuthor(), Comparator.nullsFirst(String::compareTo));
        if (result == 0) {
            result = b1.getYear() - b2.getYear();
        }
        if (result == 0) {
            result = Objects.compare(b1.getTitle(), b2.getTitle(), Comparator.nullsFirst(String::compareTo));
        }

        return result;
    }
}
