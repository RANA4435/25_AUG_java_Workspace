package com.collection1;

import java.util.ArrayList;

import com.collection.ArrayList1;

public class Driver {
	public static void main(String[] args) {
		//default capacity is:10
		
		ArrayList<String> list = new ArrayList<String>(100);
		list.add("Kamdev");
		list.add("Rohit");
		list.add("Vishal");
		list.add("Suraj");
		list.add("Satish");
		
		list.add("Satish");
		list.add("Kamdev");
		list.add("Rohit");
		list.add("Vishal");
		list.add("Suraj");
		list.add("Satish");
		
		System.out.println(list);
		
		
	}

}
