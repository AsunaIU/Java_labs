package lr3.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.StringJoiner;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer, String> data = createMap();

        printKeysGreaterThanFive(data);
        printZeroKeyValues(data);
        System.out.println("Product of keys with value length > 5: " + multiplyKeysWithLongValues(data));
    }

    private static HashMap<Integer, String> createMap() {
        HashMap<Integer, String> data = new HashMap<>();
        data.put(0, "sun");
        data.put(1, "mouse");
        data.put(2, "planet");
        data.put(3, "cat");
        data.put(4, "flower");
        data.put(5, "river");
        data.put(6, "winter");
        data.put(7, "orange");
        data.put(8, "forest");
        data.put(9, "school");
        return data;
    }

    private static void printKeysGreaterThanFive(Map<Integer, String> data) {
        System.out.println("Values with key > 5:");

        for (Map.Entry<Integer, String> entry : data.entrySet()) {
            if (entry.getKey() > 5) {
                System.out.println(entry.getValue());
            }
        }
    }

    private static void printZeroKeyValues(Map<Integer, String> data) {
        StringJoiner joiner = new StringJoiner(", ");

        for (Map.Entry<Integer, String> entry : data.entrySet()) {
            if (entry.getKey() == 0) {
                joiner.add(entry.getValue());
            }
        }

        System.out.println("Values with key = 0: " + joiner);
    }

    private static long multiplyKeysWithLongValues(Map<Integer, String> data) {
        long product = 1;

        for (Map.Entry<Integer, String> entry : data.entrySet()) {
            if (entry.getValue().length() > 5) {
                product *= entry.getKey();
            }
        }

        return product;
    }
}
