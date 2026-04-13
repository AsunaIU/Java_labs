package lr4.tasks;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Задание 2. Вывод столбца матрицы по номеру.");
            System.out.println("Матрица:");
            for (int[] row : matrix) {
                for (int element : row) {
                    System.out.print(element + "\t");
                }
                System.out.println();
            }

            System.out.print("Введите номер столбца от 1 до " + matrix[0].length + ": ");
            int columnNumber = scanner.nextInt();
            int columnIndex = columnNumber - 1;

            if (columnIndex < 0 || columnIndex >= matrix[0].length) {
                throw new ArrayIndexOutOfBoundsException();
            }

            System.out.println("Элементы столбца " + columnNumber + ":");
            for (int[] row : matrix) {
                System.out.println(row[columnIndex]);
            }
        } catch (InputMismatchException e) {
            String invalidToken = scanner.next();
            System.out.println("Ошибка класса InputMismatchException: вместо номера столбца введено значение \""
                    + invalidToken + "\".");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ошибка класса ArrayIndexOutOfBoundsException: столбца с таким номером нет.");
        } finally {
            scanner.close();
            System.out.println("Задание 2 завершено.");
        }
    }
}
