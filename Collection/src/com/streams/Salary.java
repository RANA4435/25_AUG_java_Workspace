package com.streams;

import java.util.Arrays;
import java.util.List;

public class Salary {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(10000, 15000, 20000, 25000, 30000, 35000, 20000, 40000, 45000, 50000);

		System.out.println("Salaries: " + list);

		Integer secondHighest = list.stream().distinct().sorted((a, b) -> b.compareTo(a)).skip(1).findFirst()
				.orElse(null);

		System.out.println("Second Highest Salary: " + secondHighest);
	}
}