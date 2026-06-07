package lr6.tasks;

import java.util.Arrays;

public class Task5 {
    public static int findMax(int[] array) throws InterruptedException {
        int numThreads = Runtime.getRuntime().availableProcessors();
        int chunkSize = (array.length + numThreads - 1) / numThreads;
        int[] localMaxes = new int[numThreads];
        Thread[] threads = new Thread[numThreads];

        for (int i = 0; i < numThreads; i++) {
            final int threadIndex = i;
            final int start = i * chunkSize;
            final int end = Math.min(start + chunkSize, array.length);
            localMaxes[threadIndex] = Integer.MIN_VALUE;

            threads[i] = new Thread(() -> {
                int localMax = Integer.MIN_VALUE;
                for (int j = start; j < end; j++) {
                    if (array[j] > localMax) {
                        localMax = array[j];
                    }
                }
                localMaxes[threadIndex] = localMax;
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        int max = Integer.MIN_VALUE;
        for (int localMax : localMaxes) {
            if (localMax > max) {
                max = localMax;
            }
        }
        return max;
    }

    public static void main(String[] args) throws InterruptedException {
        int[] array = {3, 7, 1, 15, 9, 2, 8, 14, 5, 11};
        System.out.println("Массив: " + Arrays.toString(array));
        System.out.println("Количество потоков: " + Runtime.getRuntime().availableProcessors());
        System.out.println("Максимальный элемент: " + findMax(array));
    }
}
