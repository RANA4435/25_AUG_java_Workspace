package com.streams;

import java.util.Map;
import java.util.stream.Collectors;

public class Converts {
	public static void main(String[] args) {
		String str = "Apple";
		
		str.chars().forEach(k->System.out.println(k));// It will give the Ascii value of the String value
		
		str.chars().mapToObj(c->(char)c).forEach(n->System.out.println(n));// it map into the separate
		
		Map<Object, Long> result= str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(n->n,Collectors.counting()));
		System.out.println(result);
	}

}
