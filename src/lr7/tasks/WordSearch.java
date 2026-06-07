package lr7.tasks;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class WordSearch {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите имя файла: ");
        String fileName = scanner.nextLine();

        System.out.print("Введите слово для поиска: ");
        String searchWord = scanner.nextLine();
        scanner.close();

        int matchCount = 0;
        int lineNumber = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.toLowerCase().contains(searchWord.toLowerCase())) {
                    System.out.println("Строка " + lineNumber + ": " + line);
                    matchCount++;
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
            return;
        }

        if (matchCount == 0) {
            System.out.println("Слово \"" + searchWord + "\" не найдено.");
        } else {
            System.out.println("Итого строк с вхождением: " + matchCount);
        }
    }
}
