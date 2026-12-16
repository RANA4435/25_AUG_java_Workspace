package com.collection.failsafe;

import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Driver2 {
	public static void main(String[] args) {
		ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<String, Integer>();
		map.put("Kamdev", 87647874);
		map.put("Pawan", 87647889);
		map.put("Suraj", 35653);
		map.put("Satish", 534765435);
		
		Set<Entry<String, Integer>> set = map.entrySet();
		Iterator<Entry<String, Integer>> itr = set.iterator();
		while (itr.hasNext()) {
			Entry<String, Integer> element = itr.next();
			
			map.put("Varshit", 98578);
			/***when you add the element it does not throw any exception
			 * when you remove the elements it does not throw any exception 
			 * And it is a part of the fail safe
			 * HashMAp does not have the iterator so we need to convert it into the Set interface
			 * 
			 */
			System.out.println(element);
			
		}
		
		
	}

}
