package com.streams;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class NonRepeatin {
	public static void main(String[] args) {
		String name = "Swiss";
		Optional<Character> result = name.chars().mapToObj(c -> (char) c)
				.filter(r -> name.indexOf(r) == name.lastIndexOf(r)).findFirst();
		System.out.println(result.get());
	}

}
