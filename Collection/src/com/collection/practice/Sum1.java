package com.collection.practice;

import java.util.ArrayList;

public class Sum1 {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(10);
		list.add(3);
		list.add(5);
		list.add(9);

		int sum = 0;

		for (Integer value : list) {
			sum = sum + value;

		}
		System.out.println(sum);
	}

}
