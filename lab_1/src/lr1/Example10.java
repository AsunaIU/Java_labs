package lr1;

import java.util.Scanner;
import java.time.Year;

public class Example10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter your year of birth: ");
        int birthYear = in.nextInt();

        int currentYear = Year.now().getValue(); // текущий год автоматически
        int age = currentYear - birthYear;

        System.out.println("Your age is: " + age);
        in.close();
    }
}
