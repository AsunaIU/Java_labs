package timus.task_1243;

import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Читаем число через BigInteger, так как N может быть до 10^50
        // — это не влезает ни в int, ни в long
        BigInteger n = scanner.nextBigInteger();

        // Остаток от деления на 7 — это и есть доля Белоснежки
        // (то, что не делится поровну между гномами)
        System.out.println(n.remainder(BigInteger.valueOf(7)));
    }
}
