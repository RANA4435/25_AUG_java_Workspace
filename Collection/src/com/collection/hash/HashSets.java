package com.collection.hash;

import java.util.HashSet;

public class HashSets {
	public static void main(String[] args) {
		
		String name = "Kamdev";
		int hash = name.hashCode();
		System.out.println(hash);
		 
		
		//int index= hash &15;this is till java 7 only
		int spreadHash = hash^(hash >>> 16);
		int index =spreadHash&15;
		System.out.println(index);
		
		//default capacity is 16
		HashSet<String> set = new HashSet<String>();
		set.add("Kamdev");
		set.add("Satish");
		set.add("Suraj");
		set.add("Dilip");
		
		System.out.println(set);
	}

}
