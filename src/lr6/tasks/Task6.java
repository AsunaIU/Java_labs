package lr6.tasks;

import java.util.Arrays;

public class Task6 {
    public static long sumArray(int[] array) throws InterruptedException {
        int numThreads = Runtime.getRuntime().availableProcessors();
        int chunkSize = (array.length + numThreads - 1) / numThreads;
        long[] partialSums = new long[numThreads];
        Thread[] threads = new Thread[numThreads];

        for (int i = 0; i < numThreads; i++) {
            final int threadIndex = i;
            final int start = i * chunkSize;
            final int end = Math.min(start + chunkSize, array.length);

            threads[i] = new Thread(() -> {
                long sum = 0;
                for (int j = start; j < end; j++) {
                    sum += array[j];
                }
                partialSums[threadIndex] = sum;
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        long total = 0;
        for (long part : partialSums) {
            total += part;
        }
        return total;
    }

    public static void main(String[] args) throws InterruptedException {
        int[] array = {3, 7, 1, 15, 9, 2, 8, 14, 5, 11};
        System.out.println("Массив: " + Arrays.toString(array));
        System.out.println("Количество потоков: " + Runtime.getRuntime().availableProcessors());
        System.out.println("Сумма элементов: " + sumArray(array));
    }
}
