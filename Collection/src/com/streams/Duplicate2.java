package com.streams;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Duplicate2 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Suraj","Satish","Suraj","Satish","Suraj","Satish");
		
		
		Set<String> set = new HashSet<String>();
		
		List<String> result=   list.stream().filter(w->!set.add(w)).collect(Collectors.toList());
		System.out.println(result);
	}

}
