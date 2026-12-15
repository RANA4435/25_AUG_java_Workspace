package com.collection.iterator;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Driver10 {
	public static void main(String[] args) {
		Set<String> set = new HashSet<String>();
		set.add("Rub");
		set.add("Pinky");
		set.add("Div");
		set.add("Paw");
		
		for (String string : set) {
			System.out.println(string);
		}
		
		System.out.println(".....................");
		
		
		Iterator<String> itr = set.iterator();
		while (itr.hasNext()) {
			String string = (String) itr.next();
			System.err.println(string);
		}

	}

}
