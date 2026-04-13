package lr4.examples;

public class Example9 {
    public static int m() {
        try {
            System.out.println("0");
            return 55; // Выход из метода — но сначала выполняется finally
        } finally {
            System.out.println("1"); // Выполнится перед фактическим возвратом
        }
    }

    public static void main(String[] args) {
        System.out.println(m());
    }
}