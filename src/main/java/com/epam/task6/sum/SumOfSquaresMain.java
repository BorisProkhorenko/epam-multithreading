package com.epam.task6.sum;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ThreadLocalRandom;

public class SumOfSquaresMain {

    public static void main(String[] args) {
        int size = 500_000_000;
        double[] array = new double[size];
        ThreadLocalRandom rnd = ThreadLocalRandom.current();

        for (int i = 0; i < size; i++) {
            array[i] = rnd.nextDouble();
        }

        // --- Linear baseline ---
        long t0 = System.nanoTime();
        double linear = 0;
        for (double v : array) {
            linear += v * v;
        }
        long t1 = System.nanoTime();
        System.out.printf("Linear sum: %.4e (%.3f s)%n", linear, (t1 - t0) / 1e9);

        // --- ForkJoin parallel ---
        ForkJoinPool pool = new ForkJoinPool();
        SumOfSquaresTask task = new SumOfSquaresTask(array, 0, array.length);
        long t2 = System.nanoTime();
        pool.invoke(task);
        long t3 = System.nanoTime();
        double parallel = task.getResult();
        System.out.printf("ForkJoin sum: %.4e (%.3f s)%n", parallel, (t3 - t2) / 1e9);

        // --- Stream baseline ---
        long t4 = System.nanoTime();
        double stream = java.util.Arrays.stream(array)
                .map(v -> v * v)
                .sum();
        long t5 = System.nanoTime();
        System.out.printf("Stream sum: %.4e (%.3f s)%n", stream, (t5 - t4) / 1e9);

        // --- Parallel Stream ---
        long t6 = System.nanoTime();
        double parallelStream = java.util.Arrays.stream(array)
                .parallel()
                .map(v -> v * v)
                .sum();
        long t7 = System.nanoTime();
        System.out.printf("Parallel stream sum: %.4e (%.3f s)%n", parallelStream, (t7 - t6) / 1e9);
    }
}
