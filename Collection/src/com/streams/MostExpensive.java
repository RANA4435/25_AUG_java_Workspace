package com.streams;

import java.util.Arrays;
import java.util.List;

public class MostExpensive {
	public static void main(String[] args) {
		List<Integer> prices = Arrays.asList(500, 1200, 2500, 800, 3000, 1500, 4500, 2000);
		
		prices.stream().distinct().sorted((a,b)->Integer.compare(b, a)).limit(5).forEach(s->System.out.println(s));
	}

}
