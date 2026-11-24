package com.collection;

import java.util.ArrayList;

public class StartWith {
	public static void main(String[] args) {
		
		ArrayList<String> kk = new ArrayList<String>();
		kk.add("Rana");
		kk.add("Ramu");
		kk.add("Ashish");
		kk.add("Ankit");
		kk.add("Rana");
		kk.add("salman");
		kk.add("Kamdev");
		
		System.out.println("Finding the first Occurence of Rana ="+kk.indexOf("Rana"));
		kk.removeIf(name->!name.startsWith("A"));
		System.out.println("filters name that starts with A="+kk);
		
		
	}
}
