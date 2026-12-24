package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver8 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(1, 3, 5, 3, 4, 6, 8, 9, 10, 12);

		// Without converting it into the stream we can perform multiple terminal
		// operation
		// Now here we can see that once we called the collect after that also we used
		// the other
		List<Integer> output = list.stream().filter(c -> c % 2 == 0).map(n -> n * 5).collect(Collectors.toList());
		// like here we have used the foreach which is a part of the terminal operation
		list.stream().filter(c -> c % 2 == 0).map(n -> n * 5).forEach(n -> System.out.println(n));

		// After that count as well
		long total = list.stream().filter(c -> c % 2 == 0).map(n -> n * 5).count();

		System.out.println(output);
		System.out.println(total);
	}

}
