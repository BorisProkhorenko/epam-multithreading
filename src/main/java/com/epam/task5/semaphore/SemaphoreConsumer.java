package com.epam.task5.semaphore;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;

public class SemaphoreConsumer implements Runnable {

    public final static Integer POISON_PILL = Integer.MIN_VALUE;


    private Queue<Integer> queue;
    private Semaphore mutexSemaphore;
    private Semaphore fullSemaphore;
    private Semaphore emptySemaphore;


    public SemaphoreConsumer(Queue<Integer> queue, Semaphore mutexSemaphore, Semaphore fullSemaphore, Semaphore emptySemaphore) {
        this.queue = queue;
        this.mutexSemaphore = mutexSemaphore;
        this.fullSemaphore = fullSemaphore;
        this.emptySemaphore = emptySemaphore;
    }

    @Override
    public void run() {
        while (true) {
            try {
                fullSemaphore.acquire();
                mutexSemaphore.acquire();
                if (!queue.isEmpty()) {
                    int item = queue.poll();
                    if (item == POISON_PILL) {
                        System.out.println(Thread.currentThread().getName() + " received poison pill. Exiting.");
                        mutexSemaphore.release();
                        emptySemaphore.release();
                        break;
                    }
                    // Process item
                    System.out.println(Thread.currentThread().getName()
                            + " consumed " + " queue size =" + queue.size());
                }

                mutexSemaphore.release();
                emptySemaphore.release();
                Thread.sleep(ThreadLocalRandom.current().nextInt(10, 40));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

    }
}

