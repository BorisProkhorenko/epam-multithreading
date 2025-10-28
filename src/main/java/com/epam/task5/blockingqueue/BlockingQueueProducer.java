package com.epam.task5.blockingqueue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadLocalRandom;

public class BlockingQueueProducer implements Runnable {

    private BlockingQueue<Integer> queue;
    private int count;
    private int start;

    public BlockingQueueProducer(BlockingQueue<Integer> queue, int count, int start) {
        this.queue = queue;
        this.count = count;
        this.start = start;
    }

    @Override
    public void run() {
        for (int i = start; i < count + start; i++) {
            try {
                queue.put(i);
                System.out.println(Thread.currentThread().getName()
                        + " produced " + i + " queue size =" + queue.size());
                // Simulate variable work time
                Thread.sleep(ThreadLocalRandom.current().nextInt(5, 25));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println(Thread.currentThread().getName() + " finished producing" );
        }

    }
}
