package com.collection.link;

import java.util.LinkedList;

public class Add {
	public static void main(String[] args) {
		//storing the data 
		LinkedList<String> list = new LinkedList<String>();
		list.add("Dilip");
		list.add("Abha");
		list.add("Suraj");
		list.add("soni");
		list.add("Satish");
		list.add("Sapna");
		
		list.add(6, "kamdev");
		
		System.out.println(list);
		
	}

}
