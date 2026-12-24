package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Even {
	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(1, 2, 4, 5, 6, 7, 88, 7, 6, 8);

		Stream<Integer> input = list.stream();

		//input.filter(c -> c % 2 != 0).forEach(c -> System.out.println(c));
		List<Integer> result = input.filter(c->c%2!=0).collect(Collectors.toList());
		System.out.println(result);
	}
}