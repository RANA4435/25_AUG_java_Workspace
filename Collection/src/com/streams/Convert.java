package com.streams;

import java.util.Arrays;
import java.util.List;

public class Convert {
	public static void main(String[] args) {

		List<List<String>> categories = Arrays.asList(Arrays.asList("Laptop", "Desktop"),
				Arrays.asList("Mobile", "Tablet"), Arrays.asList("Keyboard", "Mouse"));

		categories.stream().flatMap(k -> k.stream()).forEach(m -> System.out.println(m));
	}
}