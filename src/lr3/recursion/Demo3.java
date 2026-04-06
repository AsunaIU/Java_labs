package lr3.recursion;

public class Demo3 {
    private static final int LIMIT = 20;

    public static void main(String[] args) {
        int startValue = 1;
        traceRecursion(startValue, 0);
    }

    private static void traceRecursion(int value, int depth) {
        if (value < 0 || value >= LIMIT) {
            return;
        }

        String indent = "  ".repeat(depth);
        System.out.println(indent + "before recursion: " + value);
        traceRecursion(2 * value + 1, depth + 1);
        System.out.println(indent + "after recursion: " + value);
    }
}
