package com.epam.task5.semaphore;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Semaphore;

public class SemaphoreProducerConsumerImpl {

    public static void main(String[] args) throws InterruptedException {
        int producerCount = 2;
        int consumerCount = 3;
        int capacity = 10;
        Semaphore emptySemaphore = new Semaphore(capacity);
        Semaphore fullSemaphore = new Semaphore(capacity);
        Semaphore mutexSemaphore = new Semaphore(1);
        Queue<Integer> queue = new ArrayDeque<>(capacity);
        List<Thread> consumerThreads = new ArrayList<>();
        for (int i = 0; i < consumerCount; i++) {
            Thread thread = new Thread(new SemaphoreConsumer(queue, mutexSemaphore, fullSemaphore,emptySemaphore), "consumer-" + i);
            consumerThreads.add(thread);
            thread.start();
        }
        List<Thread> producerThreads = new ArrayList<>();
        for (int i = 0; i < producerCount; i++) {
            Thread thread = new Thread(new SemaphoreProducer(queue, 20, i * 20,
                    mutexSemaphore, fullSemaphore, emptySemaphore), "producer-" + i);
            producerThreads.add(thread);
            thread.start();
        }

        for (Thread t : producerThreads) {
            t.join();
        }

        for (int i = 0; i < consumerCount; i++){
            mutexSemaphore.acquire();
            queue.offer(SemaphoreConsumer.POISON_PILL);
            mutexSemaphore.release();
        }

        for (Thread t : consumerThreads) {
            t.join();
        }

        System.out.println("All done.");
    }
}
