package com.example;

import java.util.List;

public class BoundedGenericAverageExample {

    public static void main(String[] args) {
        AverageCalculator<Integer> intAvg = new AverageCalculator<>(List.of(10, 20, 30, 40, 50));
        System.out.println("Average of Integers: " + intAvg.calculateAverage());

        AverageCalculator<Double> doubleAvg = new AverageCalculator<>(List.of(10.5, 20.5, 30.0, 40.5));
        System.out.println("Average of Doubles: " + doubleAvg.calculateAverage());

        AverageCalculator<Float> floatAvg = new AverageCalculator<>(List.of(5.5f, 10.5f, 15.0f));
        System.out.println("Average of Floats: " + floatAvg.calculateAverage());
    }
}

class AverageCalculator<T extends Number> {
    private final List<T> numbers;

    public AverageCalculator(List<T> numbers) {
        this.numbers = numbers;
    }

    public double calculateAverage() {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException("List cannot be null or empty");
        }

        double sum = 0.0;
        for (T num : numbers) {
            sum += num.doubleValue();
        }
        return sum / numbers.size();
    }
}
