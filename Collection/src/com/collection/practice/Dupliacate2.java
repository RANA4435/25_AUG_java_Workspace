package com.collection.practice;

import java.util.ArrayList;
import java.util.HashSet;

public class Dupliacate2 {
	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<String>();
		list.add("Kamdev");
		list.add("Kamdev");
		list.add("kaif");
		list.add("Aamir");
		list.add("kaif");
		
		HashSet<String> set = new HashSet<String>();
		for(String value :list ) {
			if(!set.add(value)) {
				System.out.println(value);
			}
		}
		
	}

}
