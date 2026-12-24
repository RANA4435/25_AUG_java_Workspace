package com.streams;

import java.util.Arrays;
import java.util.List;

public class RemoveSort {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Bengaluru", "Mumbai", "Delhi", "Chennai", "Pune", "Hyderabad", "Kolkata",
				"Jaipur", "Ranchi", "Ahmedabad");
		
		list.stream().distinct().sorted((a,b)->a.length()-b.length()).forEach(k->System.out.println(k));
	}

}
