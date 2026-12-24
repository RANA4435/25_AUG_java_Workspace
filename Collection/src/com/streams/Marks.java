package com.streams;

import java.util.Arrays;
import java.util.List;

public class Marks {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(60, 68, 70, 90, 88, 98);

		Integer secondHighest = list.stream().distinct().sorted((a, b) -> Integer.compare(b, a)).skip(1).findFirst()
				.orElse(null);

		System.out.println(secondHighest);
	}

}
