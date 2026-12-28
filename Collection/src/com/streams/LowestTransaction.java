package com.streams;

import java.util.Arrays;
import java.util.List;

public class LowestTransaction {
	public static void main(String[] args) {
		List<Integer> transactions = Arrays.asList(5000, 2000, 1000, 4000, 2000, 3000);
		
	Integer result =	transactions.stream().distinct().sorted((a,b)->Integer.compare(a, b)).limit(2).skip(1).findFirst().orElse(null);
	System.out.println(result);
	}

}
