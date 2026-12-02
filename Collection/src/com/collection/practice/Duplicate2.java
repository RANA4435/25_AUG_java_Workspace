package com.collection.practice;

import java.util.ArrayList;
import java.util.HashSet;

public class Duplicate2 {
	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<String>();
		list.add("Suraj");
		list.add("yadav");
		list.add("raja");
		list.add("rajaji");
		list.add("rajaji");
		
		String duplicate=list.get(0);
		HashSet<String> set = new HashSet<String>();
		for(String value : list) {
			if(!set.add(value)) {
				System.out.println(value);
			}
		}
		
	}

}
