package lr3.linkedlist;

public class DemoOperations {
    public static void main(String[] args) {
        MyLinkedList list = new MyLinkedList();
        int[] values = {1, 2, 3, 4, 5};

        list.createTail(values);
        System.out.println("createTail: " + list);

        list.addFirst(0);
        System.out.println("addFirst(0): " + list);

        list.addLast(6);
        System.out.println("addLast(6): " + list);

        list.insert(3, 99);
        System.out.println("insert(3, 99): " + list);

        list.removeFirst();
        System.out.println("removeFirst(): " + list);

        list.removeLast();
        System.out.println("removeLast(): " + list);

        list.remove(2);
        System.out.println("remove(2): " + list);

        list.createHeadRec(values);
        System.out.println("createHeadRec: " + list.toStringRec());

        list.createTailRec(values);
        System.out.println("createTailRec: " + list.toStringRec());
    }
}
