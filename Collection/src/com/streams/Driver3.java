package com.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver3 {

	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Kamdev");
		list.add("Pawan");
		list.add("Suraj");
		list.add("Satish");
		list.add("Dilip");
		
		
		Stream<String> stream = list.stream();
		
		Stream<String> transform = stream.filter(c->c.startsWith("S"));
		
		List<String> result = transform.collect(Collectors.toList());
		
		System.out.println(result);
	}
}
