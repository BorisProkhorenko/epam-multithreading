package com.epam.task5.blockingqueue;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BlockingQueueProducerConsumerImpl {

    public static void main(String[] args) throws InterruptedException {
        int producerCount = 2;
        int consumerCount = 3;
        int capacity = 10;
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(capacity);
        List<Thread> consumerThreads = new ArrayList<>();
        for (int i = 0; i < consumerCount; i++) {
            Thread thread = new Thread(new BlockingQueueConsumer(queue), "consumer-" + i);
            consumerThreads.add(thread);
            thread.start();
        }
        List<Thread> producerThreads = new ArrayList<>();
        for (int i = 0; i < producerCount; i++) {
            Thread thread = new Thread(new BlockingQueueProducer(queue, 20, i * 20), "producer-" + i);
            producerThreads.add(thread);
            thread.start();
        }

        for (Thread t : producerThreads) {
            t.join();
        }

        for (int i = 0; i < consumerCount; i++){
            queue.put(BlockingQueueConsumer.POISON_PILL);
        }

        for (Thread t : consumerThreads) {
            t.join();
        }

        System.out.println("All done.");


    }


}
