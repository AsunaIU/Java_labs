package lr3.collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.ListIterator;

public class JosephusProblem {
    private static final int PEOPLE_COUNT = 50_000;

    public static void main(String[] args) {
        long arrayListStart = System.nanoTime();
        int arrayListWinner = solveWithArrayList(PEOPLE_COUNT);
        long arrayListTime = toMillis(System.nanoTime() - arrayListStart);

        long linkedListStart = System.nanoTime();
        int linkedListWinner = solveWithLinkedList(PEOPLE_COUNT);
        long linkedListTime = toMillis(System.nanoTime() - linkedListStart);

        System.out.println("ArrayList winner: " + arrayListWinner + ", time = " + arrayListTime + " ms");
        System.out.println("LinkedList winner: " + linkedListWinner + ", time = " + linkedListTime + " ms");

        if (linkedListTime < arrayListTime) {
            System.out.println("LinkedList is faster because removing the current element only changes links.");
        } else if (linkedListTime > arrayListTime) {
            System.out.println("ArrayList is faster here because indexed access and cache locality offset element shifts.");
        } else {
            System.out.println("Both implementations showed the same time in this run.");
        }
    }

    private static int solveWithArrayList(int peopleCount) {
        ArrayList<Integer> people = new ArrayList<>(peopleCount);

        for (int person = 1; person <= peopleCount; person++) {
            people.add(person);
        }

        int index = 0;
        while (people.size() > 1) {
            index = (index + 1) % people.size();
            people.remove(index);
        }

        return people.get(0);
    }

    private static int solveWithLinkedList(int peopleCount) {
        LinkedList<Integer> people = new LinkedList<>();

        for (int person = 1; person <= peopleCount; person++) {
            people.add(person);
        }

        ListIterator<Integer> iterator = people.listIterator();
        boolean shouldRemove = false;

        while (people.size() > 1) {
            if (!iterator.hasNext()) {
                iterator = people.listIterator();
            }

            iterator.next();

            if (shouldRemove) {
                iterator.remove();
            }

            shouldRemove = !shouldRemove;
        }

        return people.getFirst();
    }

    private static long toMillis(long nanos) {
        return nanos / 1_000_000;
    }
}
