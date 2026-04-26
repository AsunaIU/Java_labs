package lr2.timus2.task_1787;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int n = sc.nextInt();

        int queue = 0;

        for (int i = 0; i < n; i++) {
            int arrived = sc.nextInt();
            queue += arrived;
            queue -= k;
            if (queue < 0) queue = 0;
        }

        System.out.println(queue);
    }
}