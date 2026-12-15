package com.collection.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver3 {
	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Rana");
		list.add("Yadav");
		list.add("Singh");

		// Using for loop we can traverse the elements one by one
		for (int index = 0; index < list.size(); index++) {
			System.out.println(list.get(index));
		}

		System.err.println("..............................");

		// now using the forEach we can traverse the elements one by one

		for (String string : list) {
			System.out.println(string);
		}

		System.out.println(".....................");

		// And the most important is By using the Iterator we can access/traverse the
		// elements one by one But one important point is that it always goes to the
		// forward direction
		
		Iterator<String> itr = list.iterator();
		while (itr.hasNext()) {
			String string = (String) itr.next();
			System.out.println(string);
		}

	}

}
