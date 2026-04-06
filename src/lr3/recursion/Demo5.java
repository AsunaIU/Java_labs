package lr3.recursion;

public class Demo5 {
    public static void main(String[] args) {
        int number = 6;
        int result = fibonacciWithTrace(number, "");
        System.out.println("fibonacci(" + number + ") = " + result);
    }

    private static int fibonacciWithTrace(int number, String indent) {
        System.out.println(indent + "fib(" + number + ")");

        if (number <= 1) {
            return number;
        }

        int left = fibonacciWithTrace(number - 1, indent + "  ");
        int right = fibonacciWithTrace(number - 2, indent + "  ");
        int result = left + right;

        System.out.println(indent + "result fib(" + number + ") = " + result);
        return result;
    }
}
