package com.streams;

import java.util.Arrays;
import java.util.List;

// calculate the list 

public class Transaction {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(1000, 1254, 76467, 56386, 6789);

		System.out.println(list);

		System.out.println(list.stream().map(c -> c).count());

		System.out.println(list.stream().mapToInt(c -> c).sum());
	}

}
