package timus.task_1327;

import java.util.Scanner;

// Янус сжигает предохранитель в нечётные рабочие дни (1, 3, 5, ...)
// Нужно подсчитать количество нечётных чисел на отрезке [A, B]

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println((b + 1) / 2 - a / 2);
    }
}

