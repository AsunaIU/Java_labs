package lr8.excel;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;

public class ExcelImproved {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите путь к файлу Excel: ");
        String filePath = scanner.nextLine();

        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("Ошибка: файл \"" + filePath + "\" не найден. Проверьте путь и повторите попытку.");
            return;
        }

        XSSFWorkbook workbook = null;
        while (workbook == null) {
            try (FileInputStream inputStream = new FileInputStream(filePath)) {
                workbook = new XSSFWorkbook(inputStream);
            } catch (IOException e) {
                System.out.println("Ошибка: неправильный формат файла. Убедитесь, что это файл .xlsx.");
                System.out.print("Введите другой путь к файлу: ");
                filePath = scanner.nextLine();
                file = new File(filePath);
                if (!file.exists()) {
                    System.out.println("Ошибка: файл \"" + filePath + "\" не найден.");
                    return;
                }
            }
        }

        String sheetName = null;
        XSSFSheet sheet = null;
        while (sheet == null) {
            System.out.print("Введите имя листа: ");
            sheetName = scanner.nextLine();
            sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                System.out.println("Лист \"" + sheetName + "\" не найден. Доступные листы:");
                for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                    System.out.println(" - " + workbook.getSheetName(i));
                }
                System.out.println("Попробуйте ввести правильное имя листа.");
            }
        }

        System.out.println("\nСодержимое листа \"" + sheetName + "\":");
        for (Row row : sheet) {
            for (Cell cell : row) {
                System.out.print(cell.toString() + "\t");
            }
            System.out.println();
        }

        try {
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
