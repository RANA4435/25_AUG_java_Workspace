package com.collection.iterator;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Driver1 {
	public static void main(String[] args) {
		Set<String> set = new HashSet<String>();
		set.add("Kamdev");
		set.add("Satish");
		set.add("suraj");
		set.add("Dilip");
		
		
		//it can iterate through the Iterator
		
		Iterator<String> itr = set.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
			
		}
	}

}
