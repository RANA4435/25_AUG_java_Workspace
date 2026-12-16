package com.collection.failsafe;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class Driver {
	public static void main(String[] args) {
		CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<String>();

		list.add("Kamdev");
		list.add("Rana");
		list.add("Akash");
		list.add("Yadav");
		list.add("Rohan");
		list.add("Singh");

		Iterator<String> itr = list.iterator();
		while (itr.hasNext()) {
			String string = (String) itr.next(); 
			list.add("Suraj");// it will print or iterate 5 times just because of the above list we have added
								// the elements
			list.set(6, "Dilip");
			System.out.println(string);
		}
		System.out.println(list);
	}

}
