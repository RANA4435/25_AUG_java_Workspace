package com.collection.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Backward {
	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Kamdev");
		list.add("Pawan");
		list.add("Satish");
		list.add("Suraj");

		ListIterator<String> listi = list.listIterator();
		System.out.println("In the Forward Traversal");

		while (listi.hasNext()) {
			String string = (String) listi.next();
			System.out.println(string);
		}

		ListIterator<String> listit = list.listIterator(list.size());
		System.out.println("In the Backward traversal");

		while (listit.hasPrevious()) {

			String string1 = listit.previous();

			System.out.println(string1);
		}
	}

}
