
package com.collection.iterator;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ListIter {

	public static void main(String[] args) {

		List<String> list = new ArrayList<String>();

		list.add("Kamdev");
		list.add("Pawan");
		list.add("Daksh");
		list.add("Masood");

		ListIterator<String> listi = list.listIterator();

		System.out.println("Forward Traversal:");

		while (listi.hasNext()) {
			System.out.println(listi.next());
		}

		ListIterator<String> listit = list.listIterator(list.size());

		System.out.println("Backward Traversal:");

		while (listit.hasPrevious()) {
			System.out.println(listit.previous());
		}
	}
}
