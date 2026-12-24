package com.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Numbers {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<Integer>();
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);
		list.add(5);
		list.add(6);
		list.add(7);
		
		Stream<Integer> stream = list.stream();
		
		Stream<Integer> transform = stream.filter(c->c % 2 ==0);
		
		List<Integer> result = transform.collect(Collectors.toList());
		long result1 = transform.count();
		
		System.out.println(result1);
	
		
		System.out.println(result);
	}

}
