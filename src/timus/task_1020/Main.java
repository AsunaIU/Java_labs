package timus.task_1020;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US);

        int n = in.nextInt();
        double r = in.nextDouble();

        double[] x = new double[n];
        double[] y = new double[n];

        for (int i = 0; i < n; i++) {
            x[i] = in.nextDouble();
            y[i] = in.nextDouble();
        }
        in.close();

        double perimeter = 0.0;

        for (int i = 0; i < n; i++) {
            int next = (i + 1) % n;
            perimeter += Math.hypot(x[next] - x[i], y[next] - y[i]);
        }

        double answer = perimeter + 2.0 * Math.PI * r;
        System.out.printf(Locale.US, "%.2f%n", answer);
    }
}
