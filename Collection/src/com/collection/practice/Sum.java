package com.collection.practice;

import java.util.ArrayList;

public class Sum {
	public static void main(String[] args) {
		ArrayList<Integer> set = new ArrayList<Integer>();
		set.add(10);
		set.add(20);
		set.add(30);
		set.add(40);
		set.add(50);
		
		
		//System.out.println(set);
		int sum=0;
		for(Integer value:set) {
			sum =sum+value;
			
		}
		System.out.println(sum);
		
	}

}
