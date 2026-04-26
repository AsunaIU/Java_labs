package lr4.examples;

public class Example14 {
    public static void m(int x) throws ArithmeticException {
        int h = 10 / x; // Бросит исключение если x == 0
    }

    public static void main(String[] args) {
        try {
            int l = args.length;
            System.out.println("размер массива= " + l);
            m(l); // Обрабатываем исключение здесь, а не в m()
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: Деление на ноль");
        }
    }
}