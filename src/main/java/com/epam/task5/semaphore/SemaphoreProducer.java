package com.epam.task5.semaphore;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;

public class SemaphoreProducer implements Runnable {

    private Queue<Integer> queue;
    private int count;
    private int start;
    private Semaphore mutexSemaphore;
    private Semaphore fullSemaphore;
    private Semaphore emptySemaphore;

    public SemaphoreProducer(Queue<Integer> queue, int count, int start, Semaphore mutexSemaphore, Semaphore fullSemaphore, Semaphore emptySemaphore) {
        this.queue = queue;
        this.count = count;
        this.start = start;
        this.mutexSemaphore = mutexSemaphore;
        this.fullSemaphore = fullSemaphore;
        this.emptySemaphore = emptySemaphore;
    }

    @Override
    public void run() {
        for (int i = start; i < count + start; i++) {
            try {
                emptySemaphore.acquire();
                mutexSemaphore.acquire();
                queue.offer(i);
                System.out.println(Thread.currentThread().getName()
                        + " produced " + i + " queue size =" + queue.size());
                mutexSemaphore.release();
                fullSemaphore.release();
                // Simulate variable work time
                Thread.sleep(ThreadLocalRandom.current().nextInt(5, 25));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
          }
            System.out.println(Thread.currentThread().getName() + " finished producing" );
        }

    }
}
