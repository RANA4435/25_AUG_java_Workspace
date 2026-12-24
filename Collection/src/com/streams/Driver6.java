package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver6 {
	public static void main(String[] args) {
		List<Integer> input = Arrays.asList(1, 3, 5, 6, 7, 7);

		List<Integer> output = input.stream().filter(c -> c % 2 == 0).map(c -> c * 5).collect(Collectors.toList());
		input.stream().filter(c -> c % 2 == 0).map(c -> c * 5).forEach(n -> System.out.println(n));

		long total = input.stream().filter(c -> c % 2 == 0).map(c -> c * 5).count();
		System.out.println(total);

	}

}
