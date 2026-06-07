package lr3.linkedlist;

public class MyLinkedList {
    private Node head;

    public void createHead(int[] values) {
        head = null;

        for (int value : values) {
            addFirst(value);
        }
    }

    public void createTail(int[] values) {
        head = null;

        for (int value : values) {
            addLast(value);
        }
    }

    public void addFirst(int value) {
        Node node = createNode(value);
        node.next = head;
        head = node;
    }

    public void addLast(int value) {
        Node node = createNode(value);

        if (head == null) {
            head = node;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.next = node;
    }

    public void insert(int position, int value) {
        if (position < 0) {
            throw new IndexOutOfBoundsException("Position cannot be negative: " + position);
        }

        if (position == 0) {
            addFirst(value);
            return;
        }

        Node previous = head;
        int index = 0;

        while (previous != null && index < position - 1) {
            previous = previous.next;
            index++;
        }

        if (previous == null) {
            throw new IndexOutOfBoundsException("Position out of range: " + position);
        }

        Node node = createNode(value);
        node.next = previous.next;
        previous.next = node;
    }

    public void removeFirst() {
        requireNonEmpty();
        head = head.next;
    }

    public void removeLast() {
        requireNonEmpty();

        if (head.next == null) {
            head = null;
            return;
        }

        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }

        current.next = null;
    }

    public void remove(int position) {
        if (position < 0) {
            throw new IndexOutOfBoundsException("Position cannot be negative: " + position);
        }

        requireNonEmpty();

        if (position == 0) {
            removeFirst();
            return;
        }

        Node previous = head;
        int index = 0;

        while (previous.next != null && index < position - 1) {
            previous = previous.next;
            index++;
        }

        if (index != position - 1 || previous.next == null) {
            throw new IndexOutOfBoundsException("Position out of range: " + position);
        }

        previous.next = previous.next.next;
    }

    public void createHeadRec(int[] values) {
        head = createHeadRec(values, 0, null);
    }

    public void createTailRec(int[] values) {
        head = createTailRec(values, 0);
    }

    public String toStringRec() {
        StringBuilder builder = new StringBuilder("[");
        appendRec(head, builder);
        builder.append(']');
        return builder.toString();
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("[");
        Node current = head;

        while (current != null) {
            builder.append(current.data);
            current = current.next;

            if (current != null) {
                builder.append(", ");
            }
        }

        builder.append(']');
        return builder.toString();
    }

    private Node createNode(int value) {
        Node node = new Node();
        node.data = value;
        return node;
    }

    private void requireNonEmpty() {
        if (head == null) {
            throw new IllegalStateException("List is empty.");
        }
    }

    private Node createHeadRec(int[] values, int index, Node currentHead) {
        if (index == values.length) {
            return currentHead;
        }

        Node node = createNode(values[index]);
        node.next = currentHead;
        return createHeadRec(values, index + 1, node);
    }

    private Node createTailRec(int[] values, int index) {
        if (index == values.length) {
            return null;
        }

        Node node = createNode(values[index]);
        node.next = createTailRec(values, index + 1);
        return node;
    }

    private void appendRec(Node node, StringBuilder builder) {
        if (node == null) {
            return;
        }

        builder.append(node.data);

        if (node.next != null) {
            builder.append(", ");
            appendRec(node.next, builder);
        }
    }
}
