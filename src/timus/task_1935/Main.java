package timus.task_1935;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }

        // Отступ от левой обложки до первой шкурки
        int total = a[0];

        // Отступы между соседними шкурками — берём максимум требований обоих соседей
        for (int i = 1; i < n; i++) {
            total += Math.max(a[i - 1], a[i]);
        }

        // Отступ от последней шкурки до правой обложки
        total += a[n - 1];

        System.out.println(total);
    }
}