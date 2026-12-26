package com.streams;

import java.util.Arrays;
import java.util.List;

public class ShortingSecond {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10,3,4,45,3,65,7,43,89);
		
		Integer result=  list.stream().distinct().sorted((a,b)->Integer.compare(b, a)).skip(1).findFirst().orElse(null);
		System.out.println(result);
	}

}
