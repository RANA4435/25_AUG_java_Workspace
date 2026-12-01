package com.collection.practice;

import java.util.ArrayList;

public class Max {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(10);
		list.add(5);
		list.add(4);
		list.add(50);
		list.add(90);

		int max = list.get(0);// first we need to start from the initial means from the 0;

		for (Integer value : list) {// then we are using the for loop
			if (value > max) {// checking if the number is greater till to check the number till the lop
								// execute
				max = value;// storing the value
			}
		}
		System.out.println(max);// now printing the value
	}

}
