package com.collection.hash;

import java.util.HashSet;

public class Dupli {
	public static void main(String[] args) {
		HashSet<Integer> set = new HashSet<Integer>();
		set.add(10);
		set.add(20);
		set.add(30);
		set.add(10);
		set.add(40);
		set.add(null);
		set.add(null);

		System.out.println(set); // As You can see that HashSet does not allow the duplicate elements but it
									// allows atleast one null
		for(Integer value: set) {
			System.out.println(value);
		}
	}

}
