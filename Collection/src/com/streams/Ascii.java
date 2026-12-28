package com.streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Ascii {
	public static void main(String[] args) {
		String str ="Apple";
		
		List<Integer> result = str.chars().mapToObj(k->k).collect(Collectors.toList());
		System.out.println(result);
		
		 List<Character> results = str.chars().mapToObj(k->(char)k).collect(Collectors.toList());
		 System.out.println(results);
		 
			Map<Object, Long> resultss= str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(n->n,Collectors.counting()));
		   System.out.println(resultss); 
		   
	}

}
