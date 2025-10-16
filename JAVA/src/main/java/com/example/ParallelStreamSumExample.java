package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ParallelStreamSumExample {

    public static void main(String[] args) {
        // Generate a large list of integers
        List<Integer> numbers = generateLargeList(10_000_000);

        // Sequential stream sum
        long startSeq = System.currentTimeMillis();
        long sumSeq = numbers.stream()
                .mapToLong(Integer::longValue)
                .sum();
        long endSeq = System.currentTimeMillis();
        System.out.println("Sequential sum: " + sumSeq);
        System.out.println("Sequential time: " + (endSeq - startSeq) + " ms");

        // Parallel stream sum
        long startPar = System.currentTimeMillis();
        long sumPar = numbers.parallelStream()
                .mapToLong(Integer::longValue)
                .sum();
        long endPar = System.currentTimeMillis();
        System.out.println("Parallel sum: " + sumPar);
        System.out.println("Parallel time: " + (endPar - startPar) + " ms");
    }

    // Utility method to generate a large list of random integers
    private static List<Integer> generateLargeList(int size) {
        Random random = new Random();
        List<Integer> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            list.add(random.nextInt(100)); // values between 0-99
        }
        return list;
    }
}
