package com.example;

import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class CountdownLatchExample {

    public static void main(String[] args) {
        final int numberOfWorkers = 5;           // number of worker threads
        final CountDownLatch latch = new CountDownLatch(numberOfWorkers);

        // Using an ExecutorService to manage worker threads
        ExecutorService executor = Executors.newFixedThreadPool(numberOfWorkers);

        System.out.println("Main: starting " + numberOfWorkers + " worker threads...");

        for (int i = 1; i <= numberOfWorkers; i++) {
            final int workerId = i;
            executor.submit(() -> {
                try {
                    doWork(workerId);
                } finally {
                    // Important: always count down in a finally block to avoid deadlock
                    latch.countDown();
                    System.out.printf("Worker-%d: countDown() called. Remaining = %d%n", workerId, latch.getCount());
                }
            });
        }

        // Main thread waits until latch reaches zero or timeout occurs
        try {
            System.out.println("Main: waiting for workers to finish...");
            // You can wait indefinitely with latch.await();
            boolean finished = latch.await(30, TimeUnit.SECONDS); // timeout to avoid hang in demo
            if (finished) {
                System.out.println("Main: all workers finished — proceeding.");
            } else {
                System.out.println("Main: timeout while waiting for workers. Proceeding anyway.");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main: interrupted while waiting.");
        } finally {
            // Shutdown executor cleanly
            executor.shutdown();
            try {
                if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                    executor.shutdownNow();
                }
            } catch (InterruptedException e) {
                executor.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }

        // Main thread continues here
        System.out.println("Main: done.");
    }

    // Simulate some work done by worker threads
    private static void doWork(int id) {
        Random rnd = new Random();
        int workTime = 1000 + rnd.nextInt(4000); // 1s to 5s
        System.out.printf("Worker-%d: starting work (will take ~%d ms)%n", id, workTime);
        try {
            Thread.sleep(workTime);
            // Simulate success/failure or intermediate steps if needed
            System.out.printf("Worker-%d: completed work.%n", id);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.printf("Worker-%d: interrupted.%n", id);
        }
    }
}
