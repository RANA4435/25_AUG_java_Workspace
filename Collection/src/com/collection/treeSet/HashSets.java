package com.collection.treeSet;

import java.util.HashSet;
import java.util.Set;

public class HashSets {
	public static void main(String[] args) {
		// it does not allow the insertion order;
		//it does allow inly one null values ;
		//it maintain the Uniqueness;
		// and its default capacity is 16;
		
		Set<String> set =  new HashSet<String>();//O(1)
		set.add("kamdev");
		set.add("Kaif");
		set.add("Aamir");
		set.add("Satish");
		set.add("Dilip");
		set.add("sunil");
		set.add("Suraj");
		set.add("Sanjay");
		set.add("Aamir");
		
		set.add(null);
		set.add(null);
		
		System.out.println(set);
	}

}
