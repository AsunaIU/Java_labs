package lr3.collections;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.function.LongSupplier;

public class CollectionBenchmark {
    private static final int COLLECTION_SIZE = Integer.getInteger("lr3.collectionSize", 3_000_000);
    private static final long INDEX_OPS_LIMIT = Long.getLong("lr3.indexOpsLimit", 3_000_000_000L);
    private static final long INDEX_TIME_LIMIT_MS = Long.getLong("lr3.indexTimeLimitMs", 60_000L);

    public static void main(String[] args) {
        System.out.println("Collection size = " + COLLECTION_SIZE);
        System.out.println("Index operations limit = " + INDEX_OPS_LIMIT);
        System.out.println("Index time limit = " + INDEX_TIME_LIMIT_MS + " ms");
        System.out.println();

        System.out.println("Add operations:");
        printResult("ArrayList add beginning", CollectionBenchmark::benchmarkArrayListAddBeginning);
        printResult("ArrayList add middle", CollectionBenchmark::benchmarkArrayListAddMiddle);
        printResult("ArrayList add end", CollectionBenchmark::benchmarkArrayListAddEnd);
        printResult("ArrayDeque add beginning", CollectionBenchmark::benchmarkArrayDequeAddBeginning);
        printResult("ArrayDeque add end", CollectionBenchmark::benchmarkArrayDequeAddEnd);
        printResult("LinkedHashSet add end", CollectionBenchmark::benchmarkLinkedHashSetAddEnd);
        System.out.println();

        System.out.println("Remove operations:");
        printResult("ArrayList remove beginning", CollectionBenchmark::benchmarkArrayListRemoveBeginning);
        printResult("ArrayList remove middle", CollectionBenchmark::benchmarkArrayListRemoveMiddle);
        printResult("ArrayList remove end", CollectionBenchmark::benchmarkArrayListRemoveEnd);
        printResult("ArrayDeque remove beginning", CollectionBenchmark::benchmarkArrayDequeRemoveBeginning);
        printResult("ArrayDeque remove end", CollectionBenchmark::benchmarkArrayDequeRemoveEnd);
        System.out.println();

        System.out.println("Get by index:");
        printResult("ArrayList get(index)", CollectionBenchmark::benchmarkArrayListGetByIndex);
        System.out.println();

        System.out.println("Note: operations absent from the native API are not benchmarked.");
    }

    private static void printResult(String label, LongSupplier benchmark) {
        long millis = benchmark.getAsLong();
        System.out.println(label + " = " + millis + " ms");
    }

    private static long benchmarkArrayListAddBeginning() {
        ArrayList<Integer> list = createArrayList(COLLECTION_SIZE);
        return measureMillis(() -> list.add(0, -1));
    }

    private static long benchmarkArrayListAddMiddle() {
        ArrayList<Integer> list = createArrayList(COLLECTION_SIZE);
        return measureMillis(() -> list.add(list.size() / 2, -1));
    }

    private static long benchmarkArrayListAddEnd() {
        ArrayList<Integer> list = createArrayList(COLLECTION_SIZE);
        return measureMillis(() -> list.add(-1));
    }

    private static long benchmarkArrayListRemoveBeginning() {
        ArrayList<Integer> list = createArrayList(COLLECTION_SIZE);
        return measureMillis(() -> list.remove(0));
    }

    private static long benchmarkArrayListRemoveMiddle() {
        ArrayList<Integer> list = createArrayList(COLLECTION_SIZE);
        return measureMillis(() -> list.remove(list.size() / 2));
    }

    private static long benchmarkArrayListRemoveEnd() {
        ArrayList<Integer> list = createArrayList(COLLECTION_SIZE);
        return measureMillis(() -> list.remove(list.size() - 1));
    }

    private static long benchmarkArrayListGetByIndex() {
        ArrayList<Integer> list = createArrayList(COLLECTION_SIZE);
        long start = System.nanoTime();
        long limitNanos = INDEX_TIME_LIMIT_MS * 1_000_000;
        long operations = 0;
        long checksum = 0;

        while (operations < INDEX_OPS_LIMIT && System.nanoTime() - start < limitNanos) {
            checksum += list.get((int) (operations % list.size()));
            operations++;
        }

        long elapsed = System.nanoTime() - start;
        System.out.println("ArrayList get iterations = " + operations + ", checksum = " + checksum);
        return toMillis(elapsed);
    }

    private static long benchmarkArrayDequeAddBeginning() {
        ArrayDeque<Integer> deque = createArrayDeque(COLLECTION_SIZE);
        return measureMillis(() -> deque.offerFirst(-1));
    }

    private static long benchmarkArrayDequeAddEnd() {
        ArrayDeque<Integer> deque = createArrayDeque(COLLECTION_SIZE);
        return measureMillis(() -> deque.offerLast(-1));
    }

    private static long benchmarkArrayDequeRemoveBeginning() {
        ArrayDeque<Integer> deque = createArrayDeque(COLLECTION_SIZE);
        return measureMillis(deque::pollFirst);
    }

    private static long benchmarkArrayDequeRemoveEnd() {
        ArrayDeque<Integer> deque = createArrayDeque(COLLECTION_SIZE);
        return measureMillis(deque::pollLast);
    }

    private static long benchmarkLinkedHashSetAddEnd() {
        LinkedHashSet<Integer> set = createLinkedHashSet(COLLECTION_SIZE);
        return measureMillis(() -> set.add(COLLECTION_SIZE));
    }

    private static long measureMillis(Runnable action) {
        long start = System.nanoTime();
        action.run();
        return toMillis(System.nanoTime() - start);
    }

    private static long toMillis(long nanos) {
        return nanos / 1_000_000;
    }

    private static ArrayList<Integer> createArrayList(int size) {
        ArrayList<Integer> list = new ArrayList<>(size);

        for (int value = 0; value < size; value++) {
            list.add(value);
        }

        return list;
    }

    private static ArrayDeque<Integer> createArrayDeque(int size) {
        ArrayDeque<Integer> deque = new ArrayDeque<>(size);

        for (int value = 0; value < size; value++) {
            deque.offerLast(value);
        }

        return deque;
    }

    private static LinkedHashSet<Integer> createLinkedHashSet(int size) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>((int) (size / 0.75f) + 1);

        for (int value = 0; value < size; value++) {
            set.add(value);
        }

        return set;
    }
}
