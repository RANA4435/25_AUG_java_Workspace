package com.streams;

import java.util.Arrays;
import java.util.List;

public class Parallel {

	public static void main(String[] args) {

		List<String> city = Arrays.asList("Bengaluru", "Mumbai", "Delhi", "Chennai", "Hyderabad", "Pune", "Kolkata",
				"Jaipur", "Mysuru", "Kochi");

		city.stream().forEach(w -> System.out.println(w + " Execution Through: " + Thread.currentThread().getName()));
	}
}