package lr2.timus2.task_1197;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // 8 возможных ходов коня: (+-1, +-2) и (+-2, +-1)
        int[] dx = {-2, -2, -1, -1,  1,  1,  2,  2};
        int[] dy = {-1,  1, -2,  2, -2,  2, -1,  1};

        for (int i = 0; i < n; i++) {
            String cell = sc.next();
            int col = cell.charAt(0) - 'a';  // a = 0, b = 1, ...
            int row = cell.charAt(1) - '1';  // 1 = 0, 2 = 1, ...

            int count = 0;
            for (int k = 0; k < 8; k++) {
                int newCol = col + dx[k];
                int newRow = row + dy[k];
                // проверяем, что новая клетка в пределах доски
                if (newCol >= 0 && newCol < 8 && newRow >= 0 && newRow < 8) {
                    count++;
                }
            }

            System.out.println(count);
        }
    }
}
