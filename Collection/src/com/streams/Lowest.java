package com.streams;

import java.util.Arrays;
import java.util.List;

public class Lowest {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10000, 12000, 9000, 3000);

		Integer result = list.stream().sorted((a, b) -> Integer.compare(a, b)).skip(1).findFirst().orElse(null);
		System.out.println(result);

		// One of the Shortest Way to find the Result
		list.stream().distinct().sorted().limit(2).skip(1).forEach(k -> System.out.println(k));
	}

}
