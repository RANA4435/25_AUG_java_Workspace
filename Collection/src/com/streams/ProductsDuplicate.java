package com.streams;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ProductsDuplicate {
	public static void main(String[] args) {
		List<Integer> productIds = Arrays.asList(101, 102, 103, 104, 102, 105, 101);
		
		
		Set<Integer> ints = new HashSet<Integer>();
		
		List result= productIds.stream().filter(k->!ints.add(k)).collect(Collectors.toList());
		System.out.println(result);
	}

}
