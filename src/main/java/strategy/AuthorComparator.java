package strategy;

import model.Book;

import java.util.Comparator;

public class AuthorComparator implements Comparator<Book> {

    @Override
    public int compare(Book b1, Book b2) {
        int result = 0;

        result = b1.getAuthor().compareTo(b2.getAuthor());
        if (result == 0) {
            result = b1.getYear() - b2.getYear();
        }
        if (result == 0) {
            result = b1.getTitle().compareTo(b2.getTitle());
        }

        return result;
    }
}
