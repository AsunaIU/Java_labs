package lr7.tasks;

import java.io.File;
import java.util.Scanner;

public class FileSize {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите путь к файлу: ");
        String fileName = scanner.nextLine();
        scanner.close();

        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("Файл не найден: " + fileName);
            return;
        }

        if (!file.isFile()) {
            System.out.println("Указанный путь не является файлом: " + fileName);
            return;
        }

        long sizeBytes = file.length();
        System.out.println("Файл: " + file.getAbsolutePath());
        System.out.println("Размер: " + sizeBytes + " байт");
    }
}