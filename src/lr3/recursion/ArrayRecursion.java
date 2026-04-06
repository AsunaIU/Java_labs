package lr3.recursion;

import java.util.Scanner;

public class ArrayRecursion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = scanner.nextInt();
        int[] values = new int[size];

        readArray(scanner, values, 0);
        System.out.print("Array: ");
        printArray(values, 0);
        System.out.println();

        scanner.close();
    }

    private static void readArray(Scanner scanner, int[] values, int index) {
        if (index == values.length) {
            return;
        }

        System.out.print("values[" + index + "] = ");
        values[index] = scanner.nextInt();
        readArray(scanner, values, index + 1);
    }

    private static void printArray(int[] values, int index) {
        if (index == values.length) {
            return;
        }

        if (index > 0) {
            System.out.print(" ");
        }

        System.out.print(values[index]);
        printArray(values, index + 1);
    }
}
