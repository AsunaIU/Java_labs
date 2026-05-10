package lr3.linkedlist;

public class Demo6 {
    public static void main(String[] args) {
        Node first = new Node();
        Node second = new Node();
        Node third = new Node();
        Node fourth = new Node();
        Node fifth = new Node();

        first.data = 1;
        second.data = 2;
        third.data = 3;
        fourth.data = 4;
        fifth.data = 5;

        first.next = second;
        second.next = third;
        third.next = fourth;
        fourth.next = fifth;

        printList(first);
    }

    private static void printList(Node head) {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println();
    }
}
