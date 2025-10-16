package com.example;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class FileFilterLambdaExample {

    public static void main(String[] args) {
        // Directory path to filter files from
        String directoryPath = "."; // current directory
        File dir = new File(directoryPath);

        if (!dir.isDirectory()) {
            System.out.println(directoryPath + " is not a valid directory.");
            return;
        }

        // Predicate to filter .txt files
        Predicate<File> txtFileFilter = file -> file.isFile() && file.getName().endsWith(".txt");

        // Get filtered files
        List<File> filteredFiles = Arrays.stream(dir.listFiles())
                .filter(txtFileFilter)
                .collect(Collectors.toList());

        // Print filtered files
        System.out.println("Filtered .txt files in directory '" + directoryPath + "':");
        filteredFiles.forEach(file -> System.out.println(file.getName()));
    }
}
