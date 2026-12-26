package com.streams;

import java.util.Arrays;
import java.util.List;

public class Highest {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(12000,14000,2565365,80000);
		
		
	Integer resul=	list.stream().distinct().sorted((a,b)->Integer.compare(b, a)).skip(1).findFirst().orElse(null);
	System.out.println(resul);
	}

}
