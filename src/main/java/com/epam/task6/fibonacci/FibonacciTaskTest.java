package com.epam.task6.fibonacci;

import org.junit.jupiter.api.Test;

import java.util.concurrent.ForkJoinPool;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FibonacciTaskTest {

    @Test
    void testFibonacci() {
        long result = new ForkJoinPool().invoke(new FibonacciTask(40));
        assertEquals(102334155L, result);
    }
}
