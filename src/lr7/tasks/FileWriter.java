package lr7.tasks;

import java.io.*;
import java.util.Scanner;

public class FileWriter {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите название файла: ");
        String fileName = scanner.nextLine();

        System.out.print("Введите текст для записи: ");
        String text = scanner.nextLine();
        scanner.close();

        try (PrintWriter writer = new PrintWriter(new java.io.FileWriter(fileName))) {
            writer.print(text);
            System.out.println("Текст записан в файл: " + fileName);
            System.out.println("Количество записанных символов: " + text.length());
        } catch (IOException e) {
            System.out.println("Ошибка при записи в файл: " + e.getMessage());
        }
    }
}