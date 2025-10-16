package com.example;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MergeListsExample {

    public static void main(String[] args) {
        List<String> list1 = new ArrayList<>();
        list1.add("Java");
        list1.add("Python");
        list1.add("C++");

        List<String> list2 = new ArrayList<>();
        list2.add("Python");
        list2.add("Go");
        list2.add("Rust");

        List<String> merged = ListUtils.mergeAndRemoveDuplicates(list1, list2);
        System.out.println("Merged List (No Duplicates): " + merged);

        List<Integer> numList1 = List.of(1, 2, 3, 4);
        List<Integer> numList2 = List.of(3, 4, 5, 6);

        List<Integer> mergedNums = ListUtils.mergeAndRemoveDuplicates(numList1, numList2);
        System.out.println("Merged Numbers (No Duplicates): " + mergedNums);
    }
}

class ListUtils {

    // Generic method to merge two lists and remove duplicates
    public static <T> List<T> mergeAndRemoveDuplicates(List<T> list1, List<T> list2) {
        Set<T> set = new HashSet<>();
        set.addAll(list1);
        set.addAll(list2);
        return new ArrayList<>(set);
    }
}
