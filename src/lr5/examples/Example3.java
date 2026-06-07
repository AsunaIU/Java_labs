package lr5.examples;

import java.util.List;
import java.util.stream.Collectors;


// Функция, возвращающая строки, начинающиеся с заглавной буквы.

public class Example3 {

    public static void main(String[] args) {
        String text = "Напишите функцию, Которая принимает на вход список " +
                "строк и возвращает новый список, Содержащий только те строки, " +
                "которые Начинаются с большой буквы.";

        List<String> words = List.of(text.split(" "));

        System.out.println("Список слов:");
        words.forEach(System.out::println);

        List<String> result = filterCapitalizedStrings(words);

        System.out.println("\nСлова с заглавной буквы:");
        result.forEach(System.out::println);
    }

    public static List<String> filterCapitalizedStrings(List<String> list) {
        return list.stream()
                .filter(s -> !s.isEmpty() && Character.isUpperCase(s.charAt(0)))
                .collect(Collectors.toList());
    }
}
