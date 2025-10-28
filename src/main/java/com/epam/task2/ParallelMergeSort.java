package com.epam.task2;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

public class ParallelMergeSort {

    // Tune this: too small -> too many tasks; too large -> less parallelism
    private static final int SEQ_THRESHOLD = 1_500;

    public static void sort(int[] arrayToSort) {
        if (arrayToSort == null || arrayToSort.length < 2) return;
        int[] tempArray = new int[arrayToSort.length];           // one shared temp buffer
        ForkJoinPool pool = ForkJoinPool.commonPool(); // or new ForkJoinPool(nThreads)
        pool.invoke(new SortTask(arrayToSort, tempArray, 0, arrayToSort.length - 1));
        // no need to shutdown commonPool
    }

    // ---- Fork/Join task that sorts arrayToSort[low..high] ----
    private static final class SortTask extends RecursiveAction {
        private final int[] arrayToSort;
        private final int[] tempArray;
        private final int low, high;

        SortTask(int[] arrayToSort, int[] tempArray, int low, int high) {
            this.arrayToSort = arrayToSort; this.tempArray = tempArray; this.low = low; this.high = high;
        }

        @Override
        protected void compute() {
            int arrayLength = high - low + 1;
            if (arrayLength <= SEQ_THRESHOLD) {
                insertionSort(arrayToSort, low, high);
                return;
            }

            int mid = low + ((high - low) / 2);

            // Recurse in parallel: fork larger piece, compute smaller (better locality, fewer tasks)
            int leftArrayLength = mid - low + 1;
            int rightArrayLength = high - (mid + 1) + 1;

            if (leftArrayLength >= rightArrayLength) {
                SortTask left = new SortTask(arrayToSort, tempArray, low, mid);
                left.fork();
                new SortTask(arrayToSort, tempArray, mid + 1, high).compute();
                left.join();
            } else {
                SortTask right = new SortTask(arrayToSort, tempArray, mid + 1, high);
                right.fork();
                new SortTask(arrayToSort, tempArray, low, mid).compute();
                right.join();
            }

            // Small optimization: already in order?
            if (arrayToSort[mid] <= arrayToSort[mid + 1]) return;

            merge(arrayToSort, tempArray, low, mid, high);
        }
    }

    // ---- Stable merge of arrayToSort[low..mid] and arrayToSort[mid+1..high] into arrayToSort[low..high] using tempArray ----
    private static void merge(int[] arrayToSort, int[] tempArray, int low, int mid, int high) {
        // copy to tempArray
        System.arraycopy(arrayToSort, low, tempArray, low, high - low + 1);

        int i = low;       // pointer into left half
        int j = mid + 1;  // pointer into right half
        int k = low;       // write index into arrayToSort

        while (i <= mid && j <= high) {
            // <= keeps stability (left element precedes equal right element)
            if (tempArray[i] <= tempArray[j]) {
                arrayToSort[k++] = tempArray[i++];
            } else {
                arrayToSort[k++] = tempArray[j++];
            }
        }
        // copy leftovers (only one loop will run)
        while (i <= mid) arrayToSort[k++] = tempArray[i++];
        while (j <= high)  arrayToSort[k++] = tempArray[j++];
    }

    // ---- Tiny-range sorter: simple, cache-friendly ----
    private static void insertionSort(int[] arrayToSort, int low, int high) {
        for (int i = low + 1; i <= high; i++) {
            int x = arrayToSort[i];
            int j = i - 1;
            while (j >= low && arrayToSort[j] > x) {
                arrayToSort[j + 1] = arrayToSort[j];
                j--;
            }
            arrayToSort[j + 1] = x;
        }
    }

    // ---- Demo / verification ----
    public static void main(String[] args) {
        int n = 50_000;
        int[] data = new Random(42).ints(n, 0, 1_000_000).toArray();

        int[] copy = Arrays.copyOf(data, data.length);
        System.out.println("Sorting " + n + " ints in parallel...");
        long t0 = System.nanoTime();
        ParallelMergeSort.sort(data);
        long t1 = System.nanoTime();

        // Sanity checks
        if (!isSorted(data)) throw new AssertionError("Not sorted!");
        Arrays.sort(copy);
        if (!Arrays.equals(copy, data)) throw new AssertionError("Mismatch vs Arrays.sort()");

        System.out.printf("Done in %.3f ms%n", (t1 - t0) / 1e6);
    }

    private static boolean isSorted(int[] arrayToSort) {
        for (int i = 1; i < arrayToSort.length; i++) if (arrayToSort[i] < arrayToSort[i - 1]) return false;
        return true;
    }
}

