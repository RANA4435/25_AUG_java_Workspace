package com.streams;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Duplicates {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("HR", "IT", "SALES", "IT", "SALES", "FINANCE");
		
		Set<String> set = new HashSet<String>();
		
		 List<String> output= list.stream().filter(k-> !set.add(k)).distinct().collect(Collectors.toList());
		 System.out.println(output);
	}

}
