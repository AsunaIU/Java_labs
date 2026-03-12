package timus.task_1264;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long N = in.nextLong();
        long M = in.nextLong();
        in.close();

        long seconds = N * (M + 1);
        System.out.println(seconds);
    }
}