package lr2.task3;

/**
 * Класс Encrypt отвечает за шифрование и дешифрование строки.
 */
public class Encrypt {

    /**
     * Метод шифрует (или дешифрует) строку, сдвигая каждый символ на величину shift в таблице символов Unicode.
     * @param text  строка, которую нужно преобразовать
     * @param shift величина сдвига (положительная — шифрование, отрицательная — дешифрование)
     * @return преобразованная строка
     */

    public static String process(String text, int shift) {

        char[] chars  = text.toCharArray();
        char[] result = new char[chars.length];

        for (int i = 0; i < chars.length; i++)
            result[i] = (char)(chars[i] + shift);

        return new String(result);
    }
}
