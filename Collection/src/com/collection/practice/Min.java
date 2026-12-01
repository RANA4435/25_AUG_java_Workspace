package com.collection.practice;

import java.util.ArrayList;

public class Min {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		list.add(60);
		
		int min = list.get(0);
		
		for(Integer value : list) {
			if(value<min) {
			min=value;	
			}
		}
		System.out.println(min);
	}

}
