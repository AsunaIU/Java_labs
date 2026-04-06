package lr3.recursion;

public class Demo2 {
    private static final int LIMIT = 20;

    public static void main(String[] args) {
        int startValue = 1;
        printReverseSequence(startValue);
        System.out.println();
    }

    private static void printReverseSequence(int value) {
        if (value < 0 || value >= LIMIT) {
            return;
        }

        printReverseSequence(2 * value + 1);
        System.out.print(value + " ");
    }
}
