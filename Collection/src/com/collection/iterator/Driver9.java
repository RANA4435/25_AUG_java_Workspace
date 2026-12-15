package com.collection.iterator;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Driver9 {
	public static void main(String[] args) {
		//ListIterator
		//It only works with the list interface 
		List<String> list = new ArrayList<String>();
		list.add("Kamdev");
		list.add("rana");
		list.add("Pawan");
		list.add("yadav");
		
		ListIterator<String> itr = list.listIterator();
		while (itr.hasNext()) {
			String string = (String) itr.next();
			System.out.println(string);
		}
 	}

}
