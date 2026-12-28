package org.example.test;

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
                        return;
                        default:
                            System.out.println("Выбран несуществующий вариант");
                }
            }
        }
    }
}
