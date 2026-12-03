package com.collection.practice;

import java.util.HashSet;

public class Collis {
	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
		
		String name = "FB";
		String name1 = "Ea";

		int hash = name.hashCode();
		int hash1 = name1.hashCode();

		int spreadHash = hash ^ (hash >>> 16);
		int spreadHash1 = hash1 ^ (hash1 >> 16);

		int hash3 = spreadHash1 & 15;
		int hash2 = spreadHash & 15;
		System.out.println(hash2);
		System.out.println(hash3);
		
		
		set.add("FB");
		set.add("Ea");
		System.out.println(set);
		System.out.println("FB".hashCode());

		
	}

}
