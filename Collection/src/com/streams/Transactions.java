package com.streams;

import java.util.Arrays;
import java.util.List;

public class Transactions {
	public static void main(String[] args) {
		List<Integer> transactions = Arrays.asList(5000, 15000, 25000, 8000, 30000, 12000);
		
		transactions.stream().filter(k->k>10000).sorted((a,b)->Integer.compare(b, a)).forEach(s->System.out.println(s));
	}

}
