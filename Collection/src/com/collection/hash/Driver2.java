package com.collection.hash;

import java.util.HashSet;

public class Driver2 {
	public static void main(String[] args) {
		String element = "CH";
		int hash = element.hashCode();
		System.out.println(hash);
		// Bitwise AND Operator hash & (N-1) --> 2149 & 15-->5th
		int spreadHash = hash ^ (hash >>> 16);

		int index = spreadHash & 15;// till java 7
		System.out.println(index);

		// default capacity is 16 and its memory areas increase by 100% when its get
		// full
		HashSet<String> set = new HashSet<String>();
		set.add("BLR");
		set.add("CH");
		set.add("DL");
		set.add("BLR");
		set.add("AHM");
		set.add("CG");

		System.out.println(set);
	}

}
