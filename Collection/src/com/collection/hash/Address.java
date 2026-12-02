package com.collection.hash;

import java.util.HashSet;

public class Address {
	public static void main(String[] args) {
		 HashSet<String> list  = new HashSet<String>();
		 list.add("Kamdev");
		 list.add("Rahul");
		 list.add("Kamu");
		 list.add("Ramu");
		 
		 //System.err.println(list);
		 
		 for(String value :list) {
			System.out.println(value); 
		 }
		 
		 
		 // to Find the hashCode Value of the kamdev 
		 String name = "Kamdev";
		 int hash =name.hashCode();
		 
		 System.out.println(hash);
		 
		 
		 // now we are going to find the index for the Kamdev
		 
		 int spreadHash = hash^(hash>>>16);
		 int index = spreadHash & 15;
		 
		 System.out.println(index);
		 
		 
	}

}
