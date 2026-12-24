package com.streams;

import java.util.Arrays;
import java.util.List;

public class Start {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Kamdev", "Rubain", "Pinky", "Divyanka");

		list.stream().filter(c -> c.startsWith("K")).forEach(System.out::println);
	}

}
