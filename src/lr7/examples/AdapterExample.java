package lr7.examples;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class AdapterExample {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите путь к входному файлу: ");
        String inputFileName = scanner.nextLine();
        System.out.print("Введите путь к выходному файлу: ");
        String outputFileName = scanner.nextLine();
        scanner.close();

        try (InputStream inputStream           = new FileInputStream(inputFileName);
             InputStreamReader inputReader     = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
             BufferedReader    bufferedReader  = new BufferedReader(inputReader);
             OutputStream outputStream         = new FileOutputStream(outputFileName);
             OutputStreamWriter outputWriter   = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8);
             BufferedWriter     bufferedWriter = new BufferedWriter(outputWriter)) {

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                bufferedWriter.write(line.toUpperCase());
                bufferedWriter.newLine();
            }
            System.out.println("Данные записаны в файл: " + outputFileName);

        } catch (IOException e) {
            System.out.println("Ошибка при чтении/записи файла: " + e.getMessage());
        }
    }
}


