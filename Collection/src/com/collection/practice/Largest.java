package com.collection.practice;

import java.util.ArrayList;

public class Largest {
	public static void main(String[] args) {
		ArrayList<Integer> set = new ArrayList<Integer>();
		set.add(10);
		set.add(20);
		set.add(30);
		set.add(40);
		set.add(50);
		
		int max=set.get(0);
		for(Integer value:set) {
			if(value>max) {
				max=value;
			}
			
		}
		System.err.println(max);

	}

}
