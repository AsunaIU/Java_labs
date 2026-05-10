package lr2.task2;

public class Task2 {
    public static void main(String[] args) {

        int rows = 9; // строки
        int cols = 9; // столбцы

        int[][] matrice = new int[rows][cols]; // двумерный массив из нулей

        int num = 1;

        for (int i = 0; i < rows; i++) {
            if (i % 2 == 0) { // слева направо
                for (int j = 0; j < cols; j++) {
                    matrice[i][j] = num++;
                }
            } else { // справа налево
                for (int j = cols - 1; j >= 0; j--) {
                    matrice[i][j] = num++;
                }
            }
        }

        // вывод массива
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrice[i][j] + "\t");
            }
            System.out.println();
        }
    }
}