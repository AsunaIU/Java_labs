package lr1;

import java.util.Scanner;

public class Example9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter month name: ");
        String month = in.nextLine();

        System.out.print("Enter number of days in this month: ");
        int days = in.nextInt();

        System.out.println(month + " has " + days + " days");
        in.close();
    }
}
