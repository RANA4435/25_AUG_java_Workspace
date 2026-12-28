package com.streams;

import java.util.Arrays;
import java.util.List;

public class Sum {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
            10, 25, 30, 45, 50, 60, 75, 80, 90, 100
        );

        int sum = numbers.stream()
                         .mapToInt(Integer::intValue)
                         .sum();

        System.out.println("Sum: " + sum);
    }
}