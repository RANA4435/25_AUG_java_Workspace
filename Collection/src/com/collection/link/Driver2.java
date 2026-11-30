package com.collection.link;

import java.util.LinkedList;

public class Driver2 {
	public static void main(String[] args) {
		//storing the data in the box
		LinkedList<Integer> list = new LinkedList<Integer>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		
		list.removeFirstOccurrence(10);
		list.removeLastOccurrence(40);
		System.out.println(list);
	}

}
