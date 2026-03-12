package lr1;

import java.util.Scanner;
import java.time.Year;

public class Example11 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = in.nextLine();

        System.out.print("Enter year of birth: ");
        int year = in.nextInt();

        int currentYear = Year.now().getValue();
        int age = currentYear - year;

        System.out.println(name + ", your age is " + age + " years");
        in.close();
    }
}
