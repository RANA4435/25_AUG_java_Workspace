package com.collection.array;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Driver4 {
	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Kamdev");
		list.add("Ram");
		List<String> list1 = Collections.unmodifiableList(list);
		Iterator<String> itr = list.iterator();
		while (itr.hasNext()) {
			String string = (String) itr.next();
			
			/*
			 * it is fixed we can not add
			 * we can not remove 
			 * we can not set the value
			 */
			
			// take the example of to set the value 
			list1.set(0, "Kamdev");
			//list.add("Kujju");
			System.out.println(string);
		}
	}

}
