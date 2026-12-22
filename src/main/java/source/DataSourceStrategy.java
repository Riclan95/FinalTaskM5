package source;

import java.util.List;

import model.Book;

public interface DataSourceStrategy {
    String getName();
    List<Book> createCollection(int size);    
}
