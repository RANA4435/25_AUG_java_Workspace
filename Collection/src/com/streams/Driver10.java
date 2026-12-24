package com.streams;

import java.util.Arrays;
import java.util.List;

public class Driver10 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Bengaluru", "Mumbai", "Delhi", "Chennai", "Pune", "Hyderabad", "Kolkata",
				"Jaipur", "Ranchi", "Ahmedabad");
		
		System.out.println(list);
		
		list.stream().filter(c->c.startsWith("B")).forEach(c->System.out.println(c));
	}

}
