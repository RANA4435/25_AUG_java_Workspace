package com.streams;

import java.util.Arrays;
import java.util.List;

public class Reduce1 {
	public static void main(String[] args) {
		List<Double> orders = Arrays.asList(1200.0, 2500.0, 1800.0, 3000.0, 1500.0);
		
		Double result= orders.stream().reduce((double) 0,(a,b)->a+b);
		System.out.println(result);
	}

}
