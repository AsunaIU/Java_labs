package lr5.tasks;

import java.util.List;
import java.util.stream.Collectors;

// Функция, возвращающая числа, большие заданного значения.

public class Task9 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(5, 12, 3, 99, 47, 8, 100, 1, 56, 23);
        int threshold = 20;

        System.out.println("Исходный список: " + numbers);
        System.out.println("Порог: " + threshold);

        List<Integer> result = filterGreaterThan(numbers, threshold);
        System.out.println("Числа больше " + threshold + ": " + result);
    }

    public static List<Integer> filterGreaterThan(List<Integer> list, int threshold) {
        return list.stream()
                .filter(n -> n > threshold)
                .collect(Collectors.toList());
    }
}
