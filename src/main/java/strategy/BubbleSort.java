package strategy;

import model.Book;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class BubbleSort extends SortStrategy {
    public BubbleSort(Comparator<Book> comparator) {
        if (comparator != null) {
            this.comparator = comparator;
        }
    }

    public BubbleSort() {}

    @Override
    public List<Book> sort(List<Book> books) {
        return bubbleSort(books);
    }

    private List<Book> bubbleSort(List<Book> list) {
        Book[] items = list != null ? list.toArray(new Book[0]) : new Book[0];
        boolean needIteration = true;

        while (needIteration) {
            needIteration = false;
            for (int i = 1; i < items.length; i++) {
                if (comparator.compare(items[i], items[i-1]) < 0) {
                    swap(items, i, i-1);
                    needIteration = true;
                }
            }
        }
        return Arrays.asList(items);
    }

    private void swap(Book[] list, int left, int right) {
        Book tmp = list[left];
        list[left] = list[right];
        list[right] = tmp;
    }
}
