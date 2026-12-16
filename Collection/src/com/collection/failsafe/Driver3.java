package com.collection.failsafe;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class Driver3 {
	public static void main(String[] args) {
		CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<String>();
		list.add("Kamdev");
		list.add("Ram");

		Iterator<String> itr = list.iterator();
		while (itr.hasNext()) {
			String string = (String) itr.next();
			list.add("Shyam");
			/**
			 * it Create or take the snapShot of the existing elements and add the elements
			 * it iterate according to with the available elements
			 */
			System.out.println(string);
		}
		System.out.println(list);
	}

}
