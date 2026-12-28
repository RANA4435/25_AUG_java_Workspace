package com.streams;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Duplicates2 {
	public static void main(String[] args) {
		List<String> departments = Arrays.asList("HR", "IT", "SALES", "FINANCE", "IT", "HR", "MARKETING");
		
		Set<String> set = new HashSet<String>();
		
		 List result= departments.stream().filter(k->!set.add(k)).collect(Collectors.toList());
		 System.out.println(result); 
		 
	}

}
