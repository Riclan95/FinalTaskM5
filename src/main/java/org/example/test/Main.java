package org.example.test;

//import java.nio.file.AccessDeniedException;
//import java.nio.file.NoSuchFileException;
//import java.util.ArrayList;
//import java.util.List;
//import model.Book;
//import writer.BooksExporter;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        String choice = "";

        try (Scanner input = new Scanner(System.in)) {
            while (!choice.equals("exit")) {
                System.out.println("Выберете источник:\n" +
                        "1. Файл\n" +
                        "2. Рандом\n" +
                        "3. Вручную\n");
                choice = input.nextLine();

                switch (choice) {
                    case "1":
                        System.out.println("Вызов функционала выбора файла");
                        break;
                    case "2":
                        System.out.println("Выбор длинны массива + Вызов функционала рандома ");
                        break;
                    case "3":
                        System.out.println("Выбор длинны массива + его заполнение вручную");
                        break;
                    case "exit":
//                        break;
                        return;
                        default:
                            System.out.println("Выбран несуществующий вариант");
                }
            }
//            System.out.println("Exit from while");
//
//            List<Book> books = new ArrayList();
//            books.add(new Book.BookBuilder()
//                    .title("The Postman Always Rings Twice")
//                    .author("James Mallahan Cain")
//                    .year(1934)
//                    .build());
//            
//            BooksExporter exporter = new BooksExporter(input);
//            System.out.println("Create exporter");
//            if (exporter.export(books))
//                System.out.println("Export successful");
//            else
//                System.out.println("Export failed");
        }
    }
}
