package timus.task_2138;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next();
        long v = sc.nextLong();
        sc.close();

        long result;
        if (type.equals("GOOD")) {
            result = Long.reverseBytes(v) >>> 32;
        } else {
            result = Long.reverseBytes(v) >>> 32;
        }

        System.out.println(result);
    }
}
