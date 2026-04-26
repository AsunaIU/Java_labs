package lr5.tasks;

import java.util.List;
import java.util.stream.Collectors;

// Функция, возвращающая строки с длиной больше заданного значения

public class Task8 {
    public static void main(String[] args) {
        List<String> words = List.of(
                "кот", "собака", "гусь", "лось", "попугай", "бобр", "капибара"
        );
        int minLength = 5;

        System.out.println("Исходный список: " + words);
        System.out.println("Минимальная длина: " + minLength);

        List<String> result = filterByLength(words, minLength);
        System.out.println("Строки длиннее " + minLength + " символов: " + result);
    }

    public static List<String> filterByLength(List<String> list, int minLength) {
        return list.stream()
                .filter(s -> s.length() > minLength)
                .collect(Collectors.toList());
    }
}
