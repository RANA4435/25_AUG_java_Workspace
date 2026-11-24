package com.collection;

import java.util.ArrayList;

public class Filter {
	public static void main(String[] args) {
		
		ArrayList<String> kk = new ArrayList<String>();
		kk.add("Kamdev");
		kk.add("Arrav");
		kk.add("Ridhi");
		kk.add("Ashish");
		kk.add("Ankit");
		kk.add("Chikku");
		
		 kk.removeIf(name -> !name.startsWith("A"));		
		System.out.println("Filter the name start with the A="+kk);
	}

}
