package booksCounter;

import model.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class MultiThreadCounter {
    private Book target;
    private List<Book> books;
    private int counter =  0;

    public MultiThreadCounter(Book target, List<Book> books) {
        if (target == null) {
            throw new NullPointerException("Книга не может быть null");
        }
        if (books == null) {
            throw new NullPointerException("Список не может быть null");
        }
        if (books.isEmpty()) {
            throw new IllegalArgumentException("Список не может быть пустым");
        }
        this.target = target;
        this.books = books;
    }

    public int count()
    {
        ExecutorService executorService = Executors.newFixedThreadPool(4);
        List<Future<Integer>> futures = new ArrayList<>();

        int part = (int) Math.ceil((double) books.size() /4);
        for(int i = 0; i < 4; i++) {
            int start = part * i;
            int end = Math.min(start + part, books.size());

            Callable<Integer> callable = createTask(start, end);

            futures.add(executorService.submit(callable));
        }

        for(Future<Integer> future : futures) {
            try {
                counter += future.get();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        }
        executorService.shutdown();

       return counter;
    }

    private Callable<Integer> createTask(int start, int end) {
        return new Callable<Integer>() {
            @Override
            public Integer call() throws Exception {
                int innerCounter = 0;

                for(int j = start; j < end; j++) {
                    if (books.get(j).equals(target)) {
                        innerCounter++;
                    }
                }
                return innerCounter;
            }
        };
    }
}