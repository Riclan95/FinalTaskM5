package strategy;

import model.Book;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class InsertionSort extends SortStrategy {
    public InsertionSort(Comparator<Book> comparator) {
        if (comparator != null) {
            this.comparator = comparator;
        }
    }

    public InsertionSort() {}

    @Override
    public List<Book> sort(List<Book> books) {
        return insertionSort(books);
    }

    private List<Book> insertionSort(List<Book> list) {
        Book[] items = list != null ? list.toArray(new Book[0]) : new Book[0];

        int j;
        for (int i = 1; i < items.length; i++) {
            Book swap = items[i];
            for (j = i; j > 0 && comparator.compare(swap, items[j-1]) < 0; j--) {
                items[j] = items[j - 1];
            }
            items[j] = swap;
        }

        return Arrays.asList(items);
    }
}
