package lr2.task3;
import java.util.Scanner;

/**
 * Главный класс «Шифр Цезаря», метод main, с которого начинается выполнение программы.
 */
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите текст для шифрования:");

        String text = scanner.nextLine(); // читает строку целиком (включая пробелы)
        System.out.println("Введите ключ:");

        int key = scanner.nextInt();
        scanner.nextLine(); // очищаем буфер после nextInt(), чтобы не было проблем с nextLine()

        String encrypted = Encrypt.process(text, key); // Передаём текст и ключ

        System.out.println("Текст после преобразования: " + encrypted);

        while (true) {
            System.out.println("Выполнить обратное преобразование? (y/n)");
            String answer = scanner.nextLine().trim(); // trim() убирает лишние пробелы

            if (answer.equals("y")) {
                // Для дешифрования передаём ОТРИЦАТЕЛЬНЫЙ сдвиг (-key)
                String decrypted = Encrypt.process(encrypted, -key);
                System.out.println("Текст после обратного преобразования: " + decrypted);
                break;

            } else if (answer.equals("n")) {
                System.out.println("До свидания!");
                break;

            } else {
                System.out.println("Введите корректный ответ");
            }
        }
        scanner.close();
    }
}