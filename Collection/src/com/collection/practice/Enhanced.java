package com.collection.practice;

import java.util.ArrayList;

public class Enhanced {
	
	public static void main(String[] args) {
		String name="Kamdev";
		
		String name1="Akash";
		
		System.out.println(name.charAt(0));
		ArrayList<String> list = new ArrayList<String>();
		list.add("kamdev");
		list.add("Akash");
		list.add("Ayush");
		list.add("Suraj");
		list.add("Dilip");
		
		System.out.println(list);
		
		for(String value : list) {
			System.out.println(value);
		}
	}

}
