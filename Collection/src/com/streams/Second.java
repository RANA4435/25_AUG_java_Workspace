package com.streams;

import java.util.Arrays;
import java.util.List;

public class Second {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(25000, 35000, 45000, 55000, 65000, 75000, 85000, 95000, 95000, 100000);

		System.out.println(list);
		
//		Integer result=  list.stream().distinct().sorted((b,a)->Integer.compare(a, b)).skip(1).findFirst().orElse(null);
//		System.out.println(result);
		
		
		list.stream().distinct().sorted((a,b)->Integer.compare(b, a)).skip(1).limit(1).forEach(c->System.out.println(c));
	}

}
