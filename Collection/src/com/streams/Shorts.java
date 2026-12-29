package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Shorts {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10, 50, 20, 10, 40, 50, 30, 20);
	 List<Integer> result=	list.stream().distinct().sorted((a,b)->Integer.compare(b, a)).collect(Collectors.toList());
	 System.out.println(result);
	}

}
