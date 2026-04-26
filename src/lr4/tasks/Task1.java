package lr4.tasks;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        final int size = 5;
        int[] numbers = new int[size];
        int sum = 0;
        int positiveCount = 0;
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Задание 1. Среднее значение положительных элементов массива.");
            System.out.println("Введите " + size + " элементов типа int:");

            for (int i = 0; i < numbers.length; i++) {
                System.out.print("Элемент " + (i + 1) + ": ");
                numbers[i] = scanner.nextInt();

                if (numbers[i] > 0) {
                    sum += numbers[i];
                    positiveCount++;
                }
            }

            if (positiveCount == 0) {
                throw new ArithmeticException("положительные элементы отсутствуют");
            }

            double average = (double) sum / positiveCount;
            System.out.println("Среднее значение положительных элементов: " + average);
        } catch (InputMismatchException e) {
            String invalidToken = scanner.next();
            if (invalidToken.matches("[+-]?\\d+([.,]\\d+)?")) {
                System.out.println("Ошибка класса InputMismatchException: значение \"" + invalidToken
                        + "\" не соответствует типу int.");
            } else {
                System.out.println("Ошибка класса InputMismatchException: вместо числа введено значение \""
                        + invalidToken + "\".");
            }
        } catch (ArithmeticException e) {
            System.out.println("Ошибка класса ArithmeticException: " + e.getMessage() + ".");
        } finally {
            scanner.close();
            System.out.println("Задание 1 завершено.");
        }
    }
}
