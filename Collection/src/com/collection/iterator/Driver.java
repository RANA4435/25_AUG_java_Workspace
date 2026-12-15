package com.collection.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver {
	public static void main(String[] args) {
		
		
		List<String> list = new ArrayList<String>();
		list.add("Pawan");
		list.add("Pinky");
		list.add("Rubain");
		list.add("Divyanka");
		
		
		for(int index = 0; index<list.size(); index++) {
			System.out.println(list.get(index));
		}
		
		System.out.println("................!!");
		
		for (String string : list) {
			System.out.println(string);
		}
		
		System.out.println("...............................");
		
		Iterator<String> itr = list.iterator();
		while (itr.hasNext()) {
			String list1 =  itr.next();
			System.out.println(list1);
		}
	}

}
