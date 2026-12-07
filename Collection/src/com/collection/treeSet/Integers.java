package com.collection.treeSet;

import java.util.Set;
import java.util.TreeSet;

public class Integers {
	public static void main(String[] args) {
		//it does not have the default capacity like others
		//TreeSet is used to store the  uniqueness as well it is used to sort 
		
		Set<Integer> set = new TreeSet<Integer>();// the time complexity is O(log N)
		set.add(10);
		set.add(30);
		set.add(20);
		set.add(40);
		set.add(20);
		
		System.out.println(set);
	}

}
