package com.collection.failfast;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FailFast {
	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Akash");
		list.add("Satish");
		list.add("Pawan");
		list.add("Kamdev");

		Iterator<String> itr = list.iterator();
		while (itr.hasNext()) {
			String string = (String) itr.next();

			list.set(1, "Kamdev");
			list.add("Varshit");
			//it allows to set or replace the value 
			System.out.println(string);
		}
	}

}
