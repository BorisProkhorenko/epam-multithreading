package com.epam.task6.sum;

import java.util.concurrent.RecursiveAction;

public class SumOfSquaresTask extends RecursiveAction {
    private static final int THRESHOLD = 10_000;
    private final double[] array;
    private final int start, end;
    private double result;

    public SumOfSquaresTask(double[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    protected void compute() {
        int length = end - start;
        if (length <= THRESHOLD) {
            double sum = 0.0;
            for (int i = start; i < end; i++) {
                double v = array[i];
                sum += v * v;
            }
            result = sum;
        } else {
            int mid = start + length / 2;
            SumOfSquaresTask left = new SumOfSquaresTask(array, start, mid);
            SumOfSquaresTask right = new SumOfSquaresTask(array, mid, end);
            left.fork();
            right.compute();
            left.join();
            result = left.result + right.result;
        }
    }

    public double getResult() {
        return result;
    }
}
