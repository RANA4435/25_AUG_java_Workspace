package com.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Distinct {

	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Suraj");
		list.add("Satish");
		list.add("Shubham");
		list.add("Surendra");
		list.add("Sunny");
		list.add("Kamdev");
		list.add("Kamdev");
		
		Stream<String> stream = list.stream();
		
		//Distinct means it wont allow to print the duplicate elements
		Stream<String> tranformDistinct = stream.distinct();
		
		List<String> result = tranformDistinct.collect(Collectors.toList());
		
		System.out.println(result);
	}
}
