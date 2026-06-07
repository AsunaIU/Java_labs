package lr4.tasks;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        final int size = 5;
        byte[] numbers = new byte[size];
        int sum = 0;
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Задание 3. Сумма элементов массива типа byte.");
            System.out.println("Введите " + size + " элементов типа byte:");

            for (int i = 0; i < numbers.length; i++) {
                System.out.print("Элемент " + (i + 1) + ": ");
                numbers[i] = scanner.nextByte();

                int nextSum = sum + numbers[i];
                if (nextSum < Byte.MIN_VALUE || nextSum > Byte.MAX_VALUE) {
                    throw new ArithmeticException("сумма выходит за пределы диапазона типа byte");
                }
                sum = nextSum;
            }

            System.out.println("Сумма элементов массива: " + sum);
        } catch (InputMismatchException e) {
            String invalidToken = scanner.next();
            if (invalidToken.matches("[+-]?\\d+([.,]\\d+)?")) {
                System.out.println("Ошибка класса InputMismatchException: значение \"" + invalidToken
                        + "\" не соответствует типу byte.");
            } else {
                System.out.println("Ошибка класса InputMismatchException: вместо числа введено значение \""
                        + invalidToken + "\".");
            }
        } catch (ArithmeticException e) {
            System.out.println("Ошибка класса ArithmeticException: " + e.getMessage() + ".");
        } finally {
            scanner.close();
            System.out.println("Задание 3 завершено.");
        }
    }
}
