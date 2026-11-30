package com.collection.link;

import java.util.LinkedList;

public class TC {
	public static void main(String[] args) {
		//storing the data and checking it
		LinkedList<String> list = new LinkedList<String>();
		list.add("DL");
		list.add("BLR");
		list.add("CH");
		list.add("MUM");
		list.add("HYD");
		
		//list.add(2, "MYSORE");
		//list.get(0);
		System.err.println("Get the value at the Index numer 3:"+list.get(3));
		
		System.out.println(list);
	}

}
