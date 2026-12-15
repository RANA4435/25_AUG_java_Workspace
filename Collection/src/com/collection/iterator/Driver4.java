package com.collection.iterator;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Driver4 {
	public static void main(String[] args) {
		List<String> list = new LinkedList<String>();
		list.add("Kamdev");
		list.add("Pawan");
		list.add("Satish");
		list.add("Suraj");

		for (int inedx = 0; inedx < list.size(); inedx++) {
			System.out.println(list.get(inedx));
		}

		System.out.println("........................");
		for (String string : list) {
			System.out.println(string);
		}

		System.out.println(".........................");
		Iterator<String> itr = list.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());

		}
	}

}
