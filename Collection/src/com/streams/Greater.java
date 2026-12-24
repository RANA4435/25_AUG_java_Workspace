package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Greater {
	public static void main(String[] args) {
		List<Integer> input = Arrays.asList(1, 3, 5, 6, 8, 90, 12, 14);

		Stream<Integer> stream = input.stream();

		List<Integer> transform = stream.filter(c -> c > 10).map(n -> n * 2).collect(Collectors.toList());
		System.out.println(transform);
	}

}
