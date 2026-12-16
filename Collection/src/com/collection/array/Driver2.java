package com.collection.array;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver2 {
	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Kamdev");
		list.add("Pawan");
		list.add("Satish");
		list.add("Akash");
		
		//System.out.println(list);
		
		
		Iterator<String> itr = list.iterator();
		while (itr.hasNext()) {
			String element =  itr.next();
			
			//list.remove(0);
			
			list.set(1, "Rohan");
			System.out.println(element);
		}
		//System.out.println(list);
		
	}

}
