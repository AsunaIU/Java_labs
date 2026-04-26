package lr3.recursion;

public class Demo4 {
    public static void main(String[] args) {
        int number = 5;
        System.out.println("factorial(" + number + ") = " + factorial(number));
    }

    private static long factorial(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Factorial is undefined for negative numbers.");
        }

        if (number <= 1) {
            return 1;
        }

        return number * factorial(number - 1);
    }
}
