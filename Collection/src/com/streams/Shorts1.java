package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Shorts1 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10, 20, 30, 40, 50, 60, 70, 80);
		
	List<Integer> result=	list.stream().sorted((a,b)->Integer.compare(b, a)).skip(2).limit(3).collect(Collectors.toList());
	System.out.println(result);
	}

}
