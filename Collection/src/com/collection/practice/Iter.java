package com.collection.practice;

import java.util.HashSet;
import java.util.Iterator;

public class Iter {
	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
		set.add("Smartphone");
		set.add("Mobile");
		set.add("Laptop");
		set.add("Smartphone");
		set.add("Gadgets");
		
		
		Iterator<String> list = set.iterator();
		while(list.hasNext()) {
			System.out.println(list.hasNext());
		}
	}

}
