package com.streams;

import java.util.Arrays;
import java.util.List;

public class Driver11 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Bengaluru", "Mumbai", "Delhi", "Chennai", "Pune", "Hyderabad", "Kolkata",
				"Jaipur", "Ranchi", "Ahmedabad","Ranchi", "Ahmedabad");
		System.out.println(list);

		// converting into the upperCase
		System.out.println("Converting into the UpperCase....");
		list.stream().map(c -> c.toUpperCase()).forEach(k -> System.out.println(k));

		System.out.println("Finding the cities whose length is greater then 8...");

		list.stream().sorted().filter(c -> c.length() > 8).forEach(k -> System.out.println(k));
		
		System.out.println("Remove the duplicate ...");
		list.stream().distinct().forEach(d->System.out.println(d));
		
		System.out.println("Printing the first three cities ......");
		list.stream().limit(3).forEach(l->System.out.println(l));
		
		System.out.println("Skipping the first three..........");
		list.stream().skip(3).forEach(s->System.out.println(s));
	}

}
