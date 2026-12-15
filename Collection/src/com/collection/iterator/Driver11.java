package com.collection.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver11 {
	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Kamdev");
		list.add("Rana");
		list.add("Pawan");
		list.add("Yadav");

		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}

		System.err.println(".....................................");

		for (String string : list) {
			System.out.println(string);
		}

		System.out.println("......................................");

		Iterator<String> itr = list.iterator();
		while (itr.hasNext()) {
			// String string = itr.next(); this is also correct way to write the code
			String string = (String) itr.next();
			System.err.println(string);
		}
	}

}
