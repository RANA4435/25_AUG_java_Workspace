package com.streams;

import java.util.Arrays;
import java.util.List;

public class reverseOp {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Bengaluru", "Mumbai", "Delhi", "Chennai", "Pune", "Hyderabad", "Kolkata",
				"Jaipur", "Ranchi", "Ahmedabad");
		list.stream().sorted((a,b)->b.length()-a.length()).forEach(k->System.out.println(k));
	}

}
