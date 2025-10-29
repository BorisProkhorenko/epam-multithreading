package com.epam.task6.fibonacci;

import java.util.concurrent.RecursiveTask;

public final class FibonacciTask extends RecursiveTask<Long> {
    private static final int GRANULARITY = 10;
    private final int n;

    public FibonacciTask(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        this.n = n;
    }

    @Override
    protected Long compute() {
        if (n <= GRANULARITY) {
            return fibLinear(n);
        }

        FibonacciTask f1 = new FibonacciTask(n - 1);
        f1.fork();
        FibonacciTask f2 = new FibonacciTask(n - 2);
        long r2 = f2.compute();
        long r1 = f1.join();
        return r1 + r2;
    }

    private static long fibLinear(int k) {
        if (k <= 1) {
            return k;
        }
        long a = 0, b = 1;
        for (int i = 2; i <= k; i++) {
            long next = a + b;
            a = b;
            b = next;
        }
        return b;
    }
}


