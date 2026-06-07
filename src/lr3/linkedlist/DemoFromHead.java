package lr3.linkedlist;

import java.util.Scanner;

public class DemoFromHead {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] values = readValues(scanner);
        MyLinkedList list = new MyLinkedList();
        list.createHead(values);

        System.out.println("List created from head: " + list);
        System.out.println("Recursive output: " + list.toStringRec());
        scanner.close();
    }

    private static int[] readValues(Scanner scanner) {
        System.out.print("Enter number of elements: ");
        int size = scanner.nextInt();
        int[] values = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("values[" + i + "] = ");
            values[i] = scanner.nextInt();
        }

        return values;
    }
}
