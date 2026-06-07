package timus.task_1242;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long A = sc.nextLong();
        long B = sc.nextLong();
        long C = sc.nextLong();

        long X = sc.nextLong();
        long Y = sc.nextLong();
        long Z = sc.nextLong();

        boolean ok =
                A + C >= X &&
                B + C >= Y &&
                A + B + C >= X + Y + Z;

        if (ok) {
            System.out.println("It is a kind of magic");
        } else {
            System.out.println("There are no miracles in life");
        }
    }
}