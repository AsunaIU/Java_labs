package timus.task_2056;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int t, s = 0;

        for (int i = 0; i < n; i++) {
            t = sc.nextInt();
            s += t;

            if (t == 3) {
                System.out.println("None");
                sc.close();
                return;
            }
        }

        if (s == n * 5) {
            System.out.println("Named");
        } else if ((double) s / n >= 4.5) {
            System.out.println("High");
        } else {
            System.out.println("Common");
        }
        sc.close();
    }
}