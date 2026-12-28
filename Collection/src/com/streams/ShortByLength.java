package com.streams;

import java.util.Arrays;
import java.util.List;

public class ShortByLength {
	public static void main(String[] args) {
		List<String> employees = Arrays.asList("Rahul", "Amit", "Christopher", "Ravi", "Kamdev");

		employees.stream().sorted((a, b) -> a.length() - b.length()).forEach(k -> System.out.println(k));
	}

}
