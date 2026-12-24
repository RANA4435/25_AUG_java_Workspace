package com.streams;

import java.util.Arrays;
import java.util.List;

public class ReverseApha {

	public static void main(String[] args) {

		List<String> input = Arrays.asList("Bengaluru", "Mumbai", "Delhi", "Chennai", "Hyderabad");

		System.out.println(input);

		System.out.println("Sort the alphabet in reverse order");

		input.stream().sorted((a, b) -> b.compareTo(a)).forEach(k -> System.out.println(k));
	}
}