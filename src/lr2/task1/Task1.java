package lr2.task1;

import java.util.Random;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите размер массива: ");

        int size = scanner.nextInt();

        // Значения введенного в консоль
        System.out.println("Размер массива равен " + size);

        int[] nums = new int[size];
        Random random = new Random();

        // Заполнение случайными числами
        for (int i = 0; i < nums.length; i++) {
            nums[i] = random.nextInt(100);
            System.out.println("Элемент массива [" + i + "] = " + nums[i]);
        }

        // Поиск минимального элемента
        int min = nums[0];
        for (int i = 1; i < nums.length; i++)
            if (nums[i] < min) min = nums[i];
        System.out.println("\nМинимум: " + min);

        // Вывод всех индексов минимума
        System.out.print("Индексы: ");
        for (int i = 0; i < nums.length; i++)
            if (nums[i] == min) System.out.print(i + " ");
    }
}
