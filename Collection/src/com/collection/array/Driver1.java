package com.collection.array;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver1 {
	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Bangalore");
		list.add("Delhi");
		list.add("Ranchi");
		list.add("Gurgaon");// Mode count = 4 , And the ExpectedModeCount is = 4

		Iterator<String> itr = list.iterator();
		while (itr.hasNext()) {
			String element = itr.next();

			// Removing the element form the 2nd index
			//list.remove(2);// while Iterating if we try to remove or add an elements it will throw an
							// ConcurrentModificationException
			// And this is also called the fail fast
			System.out.println(element);
		}
	}

}
