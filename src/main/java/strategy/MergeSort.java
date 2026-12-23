package strategy;

import model.Book;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MergeSort extends SortStrategy {
    public MergeSort(Comparator<Book> comparator) {
        if (comparator != null) {
            this.comparator = comparator;
        }
    }

    public MergeSort() {}

    @Override
    public List<Book> sort(List<Book> books) {
        Book[] buffer1 = books != null ? books.toArray(new Book[0]) : new Book[0];
        Book[] buffer2 = books != null ? new Book[books.size()] : new Book[0];
        Book[] result = mergeSort(buffer1, buffer2, 0, books != null ? books.size() : 0);
        return Arrays.asList(result);
    }

    private Book[] mergeSort(Book[] buffer1, Book[] buffer2, int startIndex, int endIndex) {
        if (startIndex >= endIndex - 1) {
            return buffer1;
        }

        int middle = startIndex + (endIndex - startIndex) / 2;
        Book[] sorted1 = mergeSort(buffer1, buffer2, startIndex, middle);
        Book[] sorted2 = mergeSort(buffer1, buffer2, middle, endIndex);

        int index1 = startIndex;
        int index2 = middle;
        int destIndex = startIndex;
        Book[] result = sorted1 == buffer1 ? buffer2 : buffer1;
        while (index1 < middle && index2 < endIndex) {
            result[destIndex++] = comparator.compare(sorted1[index1], sorted2[index2]) <= 0
                    ? sorted1[index1++] : sorted2[index2++];
        }
        while (index1 < middle) {
            result[destIndex++] = sorted1[index1++];
        }
        while (index2 < endIndex) {
            result[destIndex++] = sorted2[index2++];
        }
        return result;
    }
}
