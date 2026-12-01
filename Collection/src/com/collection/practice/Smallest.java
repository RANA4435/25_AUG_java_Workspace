package com.collection.practice;

import java.util.ArrayList;

public class Smallest {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(10);
		list.add(2);
		list.add(1);
		list.add(0);
		list.add(2);
		
		
		int min = list.get(0);
		for(Integer value : list) {
			if(value<min) {
				min=value;
			}
		}
		System.out.println(min);
	}

}
