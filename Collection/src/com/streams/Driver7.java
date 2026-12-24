package com.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver7 {
	public static void main(String[] args) {
		//Task:Find out the even numbers from the given list of the integer and then multiply by 5
		//And count the number as well total
		
		
		
		
		List<Integer> list = new ArrayList<Integer>();
		list.add(10);
		list.add(3);
		list.add(4);
		list.add(7);
		list.add(8);
		list.add(9);
		list.add(6);
		list.add(2);

		Stream<Integer> stream = list.stream();

		List<Integer> transform = stream.filter(n -> n % 2 == 0).map(n -> n * 5).collect(Collectors.toList());
		System.out.println(transform);
		Stream<Integer> stream1 = list.stream();
		stream1.filter(n -> n % 2 == 0).map(n -> n * 5).forEach(n -> System.out.println(n));

		Stream<Integer> stream2 = list.stream();
		long total = stream2.filter(n -> n % 2 == 0).map(n -> n * 5).count();

		System.out.println(total);

	}

}
