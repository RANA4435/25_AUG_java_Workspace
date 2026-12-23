package com.streams;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Sorted {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<Integer>();
		list.add(10);
		list.add(8);
		list.add(7);
		list.add(3);
		list.add(16);
		list.add(20);
		
		
		Stream<Integer> stream = list.stream();
		
		Stream<Integer> tranformSort = stream.sorted();
		
		List<Integer> result = tranformSort.collect(Collectors.toList());
		
		System.out.println(result);
	}
}
