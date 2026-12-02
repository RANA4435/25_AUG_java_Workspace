package com.collection.hash;

import java.util.HashSet;

public class Remove {
	public static void main(String[] args) {
		HashSet<String> list = new HashSet<String>();
		list.add("Kamdev");
		list.add("Rana");
		list.add("Raja");
		list.add("Golu");
		
		
		list.remove("Rana");
		System.out.println(list);
	}

}
