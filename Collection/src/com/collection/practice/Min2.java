package com.collection.practice;

import java.util.ArrayList;

public class Min2 {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(2);
		list.add(7);
		list.add(1);
		list.add(5);
		list.add(5);
		int min = list.get(0);
		
		for(Integer value : list) {
			if(value<min) {
				min=value;
			}
		}
		System.out.println(min);
	}

}
