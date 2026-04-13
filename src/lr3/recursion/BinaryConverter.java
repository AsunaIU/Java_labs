package lr3.recursion;

import java.util.Scanner;

public class BinaryConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();

        System.out.println("Binary form: " + toBinary(number));
        scanner.close();
    }

    private static String toBinary(int number) {
        if (number == 0) {
            return "0";
        }

        if (number < 0) {
            return "-" + toBinary(-number);
        }

        if (number < 2) {
            return Integer.toString(number);
        }

        return toBinary(number / 2) + (number % 2);
    }
}
