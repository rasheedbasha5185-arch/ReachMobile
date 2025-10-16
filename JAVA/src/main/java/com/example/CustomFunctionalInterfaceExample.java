package com.example;

import java.util.Arrays;
import java.util.List;

public class CustomFunctionalInterfaceExample {

    public static void main(String[] args) {
        // Custom functional interface for processing a string
        StringProcessor toUpperCaseProcessor = s -> s.toUpperCase();

        String input = "hello lambda";
        System.out.println("Original: " + input);
        System.out.println("Processed: " + toUpperCaseProcessor.process(input));

        // Another example: length of a string
        StringProcessor lengthProcessor = s -> "Length: " + s.length();
        System.out.println(lengthProcessor.process(input));

        // Using with a list of strings
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        names.forEach(name -> System.out.println(toUpperCaseProcessor.process(name)));
    }
}

// Custom functional interface with a single abstract method
@FunctionalInterface
interface StringProcessor {
    String process(String str);
}
