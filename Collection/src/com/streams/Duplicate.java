package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Duplicate {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Kamdev","Kumar","Sonu","Salman","Salman");
		
		Stream<String> stream = list.stream();
		
		List<String> transform = stream.distinct().collect(Collectors.toList());
		
		System.out.println(transform);
	}

}
