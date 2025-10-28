package com.epam.task5.blockingqueue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadLocalRandom;

public class BlockingQueueConsumer implements Runnable {

    public final static Integer POISON_PILL = Integer.MIN_VALUE;

    private BlockingQueue<Integer> queue;

    public BlockingQueueConsumer(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (true) {
            try {
                int item = queue.take();
                if (item == POISON_PILL) {
                    System.out.println(Thread.currentThread().getName() + " received poison pill. Exiting.");
                    break;
                }
                // Process item
                System.out.println(Thread.currentThread().getName()
                        + " consumed " + " queue size =" + queue.size());
                Thread.sleep(ThreadLocalRandom.current().nextInt(10, 40));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

    }
}
