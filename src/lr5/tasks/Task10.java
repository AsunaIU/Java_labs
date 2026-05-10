package lr5.tasks;

import java.util.List;
import java.util.stream.Collectors;

// Функция, возвращающая строки, состоящие только из букв.

public class Task10 {
    public static void main(String[] args) {
        List<String> strings = List.of(
                "hello", "765", "test", "bug", "web",
                "front", "backend", "123"
        );

        System.out.println("Исходный список: " + strings);

        List<String> result = filterOnlyLetters(strings);
        System.out.println("Строки только из букв: " + result);
    }

    public static List<String> filterOnlyLetters(List<String> list) {
        return list.stream()
                .filter(s -> s.chars().allMatch(Character::isLetter))
                .collect(Collectors.toList());
    }
}

