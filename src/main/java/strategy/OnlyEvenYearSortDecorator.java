package strategy;

import model.Book;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class OnlyEvenYearSortDecorator extends SortStrategy {
    SortStrategy sortStrategy;

    public OnlyEvenYearSortDecorator(SortStrategy sortStrategy) {
        if (sortStrategy != null) {
            this.sortStrategy = sortStrategy;
            this.sortStrategy.setComparator(new YearComparator());
        } else {
            this.sortStrategy = new MergeSort(new YearComparator());
        }
    }

    @Override
    public List<Book> sort(List<Book> books) {
        HashMap<Integer, Book> oddBooks = new HashMap<>();
        ArrayList<Book> evenBooks = new ArrayList<>();

        if (books != null) {
            for (int i = 0; i < books.size(); ++i) {
                if (books.get(i) == null || books.get(i).getYear() % 2 == 0) {
                    evenBooks.add(books.get(i));
                } else {
                    oddBooks.put(i, books.get(i));
                }
            }
        }

        List<Book> sortedEvenBooks = sortStrategy.sort(evenBooks);

        return mergeResult(oddBooks, sortedEvenBooks);
    }

    private List<Book> mergeResult(HashMap<Integer, Book> oddBooks, List<Book> sortedEvenBooks) {
        int resultLength = oddBooks.size() + sortedEvenBooks.size();
        List<Book> result = new ArrayList<>(resultLength);
        int evenBookIndex = 0;

        for (int i = 0; i < resultLength; ++i) {
            Book oddBook = oddBooks.get(i);
            if (oddBook != null) {
                result.add(oddBook);
            } else {
                result.add(sortedEvenBooks.get(evenBookIndex));
                ++evenBookIndex;
            }
        }

        return result;
    }
}
