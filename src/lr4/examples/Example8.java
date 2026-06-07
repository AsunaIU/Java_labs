package lr4.examples;

public class Example8 {
    public static int m() {
        try {
            System.out.println("0");
            throw new RuntimeException("ошибка в методе m()");
        } catch (RuntimeException e) {
            System.out.println("Перехвачено: " + e.getMessage());
            return -1;
        } finally {
            System.out.println("1");
        }
    }

    public static void main(String[] args) {
        System.out.println(m());
    }
}
