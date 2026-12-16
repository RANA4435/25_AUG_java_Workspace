package com.collection.failsafe;

import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Driver1 {
	public static void main(String[] args) {
		ConcurrentHashMap<String, String> map = new ConcurrentHashMap<String, String>();
		map.put("Kamdev", "KD15642");
		map.put("Rohan", "RD15642");
		map.put("Akash", "AD15642");
		
		
		Set<Entry<String, String>> set =map.entrySet();
		Iterator<Entry<String, String>> itr = set.iterator();
		while (itr.hasNext()) {
			Entry<String, String> elements = itr.next();
			
			map.put("Suraj", "SK75387");
			
			System.out.println(elements);
			
		}
		System.out.println(map);
	}

}
