package com.collection.practice;

import java.util.HashSet;

public class Collision {
	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
		String name = "FB";
		String name1 = "Ea";
		
		int hash = name.hashCode();
		int hash1= name1.hashCode();
		
		System.out.println(hash);
		System.out.println(hash1);
		
		System.out.println(name.equals(name1));// its giving the false but it will occupy same bucket 
		
	}
	
	
	
	
	

}
