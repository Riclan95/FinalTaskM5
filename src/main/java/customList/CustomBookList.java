package customList;

import model.Book;

import java.util.*;

public class CustomBookList extends AbstractList<Book> {
    private Book[] books;
    private int size = 0;

    public CustomBookList() {
        this.books = new Book[15];
    }

    public CustomBookList(int capacity) {
        this.books = new  Book[capacity];
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public Book get(int index) {
        if(index < 0 || index >= size){
            throw new IndexOutOfBoundsException();
        }
        return books[index];
    }

    @Override
    public boolean add(Book book) {
        if (size == books.length) {
            int newCapacity = books.length == 0 ? 10 : books.length * 2;
            books = Arrays.copyOf(books, newCapacity);
        }
        books[size++] = book;
        return true;
    }

    @Override
    public Book remove(int index) {
        if(index < 0 || index >= size){
            throw new IndexOutOfBoundsException();
        }
        Book book = books[index];

        for(int i = index; i < size - 1; i++){
            books[i] = books[i + 1];
        }
        books[size--] = null;

        return book;
    }
}