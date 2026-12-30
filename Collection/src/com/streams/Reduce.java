package com.streams;

import java.util.Arrays;
import java.util.List;

public class Reduce {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10,20,30,40,50);
		
	 Integer result=	list.stream().reduce(0,(a,b)->a+b);
	 System.out.println(result);
	}

}
