package model;

import java.io.Serializable;
import java.time.LocalDate;

public class Book implements Serializable {
    private String title;
    private String author;
    private int year;

    private Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public static class BookBuilder {
        private String title = "Untitled";
        private String author = "Unknown author";
        private int year = 0;

        public BookBuilder title(String title) {
            if (title.isBlank()) {
                throw new IllegalArgumentException("Название не может быть пустым.");
            }
            this.title = title;
            return this;
        }

        public BookBuilder author(String author) {
            if (author.isBlank()) {
                throw new IllegalArgumentException("Поле автора не может быть пустым.");
            }
            if (!author.matches("^[a-zA-Zа-яА-ЯёЁ ]+$")) {
                throw new IllegalArgumentException("Некорректное имя автора, в имени присутствуют цифры либо знаки пунктуации.");
            }
            this.author = author;
            return this;
        }

        public BookBuilder year(int year) {
            if (year < 0) {
                throw new IllegalArgumentException("Год создания не может быть отрицательным.");
            } else if (year > LocalDate.now().getYear()) {
                throw new IllegalArgumentException("Год создания не может быть больше текущего.");
            }
            this.year = year;
            return this;
        }

        public Book build() {
            return new Book(title, author, year);
        }
    }
}
