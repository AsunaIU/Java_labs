package lr5.tasks;

import java.util.List;
import java.util.stream.Collectors;


// Функция, возвращающая строки, содержащие заданную подстроку.

public class Task6 {
    public static void main(String[] args) {
        List<String> words = List.of(
                "программирование", "раз", "функция", "лямбда",
                "программист", "объект", "класс", "разработчик", "программа"
        );
        String substring = "прог";

        System.out.println("Исходный список: " + words);
        System.out.println("Подстрока для поиска: \"" + substring + "\"");

        List<String> result = filterBySubstring(words, substring);
        System.out.println("Строки, содержащие подстроку: " + result);
    }

    public static List<String> filterBySubstring(List<String> list, String substring) {
        return list.stream()
                .filter(s -> s.contains(substring))
                .collect(Collectors.toList());
    }
}

