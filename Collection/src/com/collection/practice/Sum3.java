package com.collection.practice;

import java.util.ArrayList;

public class Sum3 {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(10);
		list.add(10);
		list.add(10);
		list.add(10);
		
		int sum=0;
		for(Integer value:list) {
			sum=value+sum;
		}
		System.out.println(sum);
	}
	

}
