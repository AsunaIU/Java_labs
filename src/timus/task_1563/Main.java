package timus.task_1563;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();

        Set<String> visited = new HashSet<>();
        int bayanCount = 0;

        for (int i = 0; i < n; i++) {
            String shop = sc.nextLine();

            if (visited.contains(shop)) {
                bayanCount++;
            } else {
                visited.add(shop);
            }
        }
        System.out.println(bayanCount);
    }
}
