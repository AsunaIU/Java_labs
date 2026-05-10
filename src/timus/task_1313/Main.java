package timus.task_1313;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] matrix = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        StringBuilder sb = new StringBuilder();
        // Всего диагоналей: 2*n - 1
        for (int d = 0; d < 2 * n - 1; d++) {
            // Начальная строка: для первых n диагоналей — сама d, дальше — последняя строка
            int startRow = Math.min(d, n - 1);
            // Начальный столбец: для первых n диагоналей — 0, дальше сдвигается вправо
            int startCol = d < n ? 0 : d - n + 1;

            int row = startRow;
            int col = startCol;
            // Идём вверх-вправо пока не выйдем за границу
            while (row >= 0 && col < n) {
                if (sb.length() > 0) sb.append(" ");
                sb.append(matrix[row][col]);
                row--;
                col++;
            }
        }

        System.out.println(sb);
    }
}

