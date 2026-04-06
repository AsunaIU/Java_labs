package timus.task_1820;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        if (n < k) {
            System.out.println(2);
        } else {
            int result = (int) Math.ceil((n * 1.0 / k) * 2.0);
            System.out.println(result);
        }

        sc.close();
    }
}