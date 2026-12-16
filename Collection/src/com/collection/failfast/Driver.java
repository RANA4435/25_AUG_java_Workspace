package com.collection.failfast;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver {
	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Kamdev");
		list.add("Satish");
		list.add("Akash");
		list.add("Pawan");

		Iterator<String> itr = list.iterator();
		while (itr.hasNext()) {
			String string = (String) itr.next();

			list.add("Name");
			// it does not allow to add or remove the elements form the list
			// if u try to add or remove the elements it will throw exception
			// it is known as also a fail fast

			// we can only set/ replace the value
			System.out.println(string);
		}
	}

}
