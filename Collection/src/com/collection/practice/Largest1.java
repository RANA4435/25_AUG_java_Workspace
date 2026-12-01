package com.collection.practice;

import java.util.ArrayList;

public class Largest1 {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(10);
		list.add(6);
		list.add(4);
		list.add(2);
		list.add(70);

		int max = list.get(0);

		for (Integer value : list) {
			if (value > max) {
				max = value;
			}
		}
		System.out.println(list);
		System.out.println("And the largest Number is :.................");
		System.out.println(max);
	}

}
