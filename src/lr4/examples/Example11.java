package lr4.examples;

public class Example11 {
    public static void main(String[] args) {
        try {
            System.out.println("0");
            throw new NullPointerException("ошибка");
        } catch (NullPointerException e) {
            System.out.println("1"); // Перехвачено
        } finally {
            System.out.println("2"); // Всегда выполняется
        }
        System.out.println("3"); // Выполняется, т.к. исключение было перехвачено
    }
}
