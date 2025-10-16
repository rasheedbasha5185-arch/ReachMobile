package com.example;

import java.util.Objects;

public class GenericPairExample {

    public static void main(String[] args) {
        Pair<String, Integer> pair1 = new Pair<>("Age", 25);
        Pair<String, Integer> pair2 = new Pair<>("Age", 25);
        Pair<String, String> pair3 = new Pair<>("Language", "Java");

        System.out.println("Pair1: " + pair1);
        System.out.println("Pair2: " + pair2);
        System.out.println("Pair3: " + pair3);

        System.out.println("\nPair1 equals Pair2? " + pair1.equals(pair2));
        System.out.println("Pair1 hashCode: " + pair1.hashCode());
        System.out.println("Pair2 hashCode: " + pair2.hashCode());
    }
}

class Pair<K, V> {
    private final K first;
    private final V second;

    public Pair(K first, V second) {
        this.first = first;
        this.second = second;
    }

    public K getFirst() {
        return first;
    }

    public V getSecond() {
        return second;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pair<?, ?> pair)) return false;
        return Objects.equals(first, pair.first) &&
                Objects.equals(second, pair.second);
    }

    @Override
    public int hashCode() {
        return Objects.hash(first, second);
    }

    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }
}
