package com.streams;

import java.util.Arrays;
import java.util.List;

public class Sort {

    public static void main(String[] args) {

        List<String> input = Arrays.asList(
            "Bengaluru", "Mumbai", "Delhi", "Chennai", "Hyderabad"
        );

        input.stream()
             .sorted((a, b) -> a.length() - b.length())
             .forEach(k -> System.out.println(k));
    }
}