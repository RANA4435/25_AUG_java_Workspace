package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Filter1 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(5, 10, 15, 20, 25, 30);
		
	List<Integer> result=	list.stream().filter(c->c>10).map(c->c*2).collect(Collectors.toList());
	System.out.println(result);
	}
	

}
