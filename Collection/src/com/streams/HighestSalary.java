package com.streams;

import java.util.Arrays;
import java.util.List;

public class HighestSalary {
	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(1000, 1254, 76467, 56386, 6789);

		list.stream().distinct().sorted((a, b) -> Integer.compare(b, a)).findFirst()
				.ifPresent(c -> System.out.println(c));

		list.stream().distinct().sorted((a, b) -> Integer.compare(b, a)).findFirst()
				.ifPresent(c -> System.out.println(c));
	}

}