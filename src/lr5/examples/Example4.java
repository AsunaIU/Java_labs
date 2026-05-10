package lr5.examples;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;


// Функция, возвращающая квадраты чисел из списка.

public class Example4 {

    public static void main(String[] args) {
        List<Integer> integers = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < 10; i++) {
            integers.add(random.nextInt(10000));
        }

        System.out.println("Список до:");
        integers.forEach(System.out::println);

        List<Integer> result = squareList(integers);

        System.out.println("\nСписок после возведения в квадрат:");
        result.forEach(System.out::println);
    }

    public static List<Integer> squareList(List<Integer> list) {
        return list.stream()
                .map(x -> x * x)
                .collect(Collectors.toList());
    }
}

