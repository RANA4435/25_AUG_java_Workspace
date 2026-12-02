package com.collection.practice;

import java.util.ArrayList;
import java.util.HashSet;

public class Duplicate1 {
	public static void main(String[] args) {
		ArrayList<Integer> set = new ArrayList<Integer>();
		
		set.add(10);
		set.add(30);
		set.add(10);
		set.add(20);
		set.add(20);
		
		HashSet<Integer> list = new HashSet();
		
		for(Integer value : set) 
		{
			if(!list.add(value)) {
				System.out.println(value);
			}
		}
	}

}
