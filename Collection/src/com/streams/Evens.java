package com.streams;

import java.util.Arrays;
import java.util.List;

public class Evens {
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(10, 25, 30, 45, 50, 60, 75, 80, 90, 100);
		
		numbers.stream().filter(n->n %2==0).forEach(k->System.out.println(k));
	}

}
