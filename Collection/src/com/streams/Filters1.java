package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Filters1 {
	public static void main(String[] args) {
		List<String> city = Arrays.asList("Bengaluru", "Mumbai", "Delhi", "Chennai", "Hyderabad", "Pune", "Kolkata",
				"Jaipur", "Mysuru", "Kochi");
		
	 long longs=	city.stream().filter(c->c.startsWith("M")).count();
	 System.out.println(longs);
	}

}
