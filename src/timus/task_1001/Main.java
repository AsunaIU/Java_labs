package timus.task_1001;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US);

        ArrayList<Double> numbers = new ArrayList<>();

        while (in.hasNextLong()) {
            long num = in.nextLong();
            numbers.add((double) num);
        }
        in.close();

        for (int i = numbers.size() - 1; i >= 0; i--) {
            System.out.printf(Locale.US, "%.4f%n", Math.sqrt(numbers.get(i)));
        }
    }
}