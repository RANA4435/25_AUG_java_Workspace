package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ArraysAslist {
	public static void main(String[] args) {
		List<List<String>> list = Arrays.asList(
			    Arrays.asList("Java", "Python"),
			    Arrays.asList("Spring", "Hibernate"),
			    Arrays.asList("SQL", "MySQL"));
		
	List<String> result=	list.stream().flatMap(lists->lists.stream()).map(k->k).collect(Collectors.toList());
	System.out.println(result);
			    
	}

}
