package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Distincts {
	public static void main(String[] args) {
		List<String> input = Arrays.asList("Bengaluru", "Mumbai", "Delhi", "Chennai", "Mumbai", "Pune", "Bengaluru",
				"Hyderabad", "Delhi", "Kolkata");

		System.out.println(input);

		System.out.println("............................... Filter");
		List<String> result = input.stream().filter(w -> w.startsWith("B")).collect(Collectors.toList());
		System.out.println(result);

		System.out.println(".................................. Using distinct");
		input.stream().distinct().forEach(c -> System.out.println(c));

		System.out.println(".................................what limit do");
		input.stream().limit(3).forEach(k -> System.out.println(k));

		System.out.println("Skip................................");
		input.stream().skip(2).forEach(s -> System.out.println(s));

		System.out.println("Sorting............");
		input.stream().sorted().forEach(k -> System.out.println(k));

		System.out.println("Sorting by Length....................");

		input.stream().sorted((a, b) -> a.length() - b.length()).forEach(c -> System.out.println(c));

		System.out.println("Sorting in the reverse order...........");

		input.stream().sorted((a, b) -> b.length() - a.length()).forEach(c -> System.out.println(c));
	}

}
