package com.streams;

import java.util.Arrays;
import java.util.List;

public class Longest {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Bengaluru", "Mumbai", "Delhi", "Chennai", "Pune", "Hyderabad", "Kolkata",
				"Jaipur", "Ranchi", "Ahmedabad");
		//list.stream().sorted((a,b)->b.compareTo(a)).forEach(k->System.out.println(k));
		String longest=   list.stream().max((a,b)->a.length()-b.length()).orElse(null);
		System.out.println(longest);
		
		list.stream().sorted((a,b)->a.length()-b.length()).forEach(null);
		String secondlongests= list.stream().sorted((a,b)->b.compareTo(a)).skip(1).findFirst().orElse(longest);
		System.out.println(secondlongests);
	}

}
