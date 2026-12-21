package strategy;

import model.Book;

import java.util.List;

public class InsertionSort extends SortStrategy {
    public InsertionSort() {
        this.comparator = new BookComparator();
    }

    @Override
    public List<Book> sort(List<Book> books) {
        return insertionSort(books);
    }

    private List<Book> insertionSort(List<Book> list) {
        Book[] items = list.toArray(new Book[0]);

        int j;
        for (int i = 1; i < items.length; i++) {
            Book swap = items[i];
            for (j = i; j > 0 && comparator.compare(swap, items[j-1]) < 0; j--) {
                items[j] = items[j - 1];
            }
            items[j] = swap;
        }

        return List.of(items);
    }
}
