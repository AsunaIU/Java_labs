package lr3.recursion;

public class Demo1 {
    private static final int LIMIT = 20;

    public static void main(String[] args) {
        int startValue = 1;
        printSequence(startValue);
        System.out.println();
    }

    private static void printSequence(int value) {
        if (value < 0 || value >= LIMIT) {
            return;
        }

        System.out.print(value + " ");
        printSequence(2 * value + 1);
    }
}
