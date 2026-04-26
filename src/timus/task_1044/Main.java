package timus.task_1044;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        in.close();

        int half = n / 2;
        int limit = 1;

        for (int i = 0; i < half; i++) {
            limit *= 10;
        }

        int[] count = new int[9 * half + 1];

        for (int number = 0; number < limit; number++) {
            int x = number;
            int sum = 0;

            for (int i = 0; i < half; i++) {
                sum += x % 10;
                x /= 10;
            }

            count[sum]++;
        }

        long answer = 0;
        for (int c : count) {
            answer += (long) c * c;
        }

        System.out.println(answer);
    }
}
