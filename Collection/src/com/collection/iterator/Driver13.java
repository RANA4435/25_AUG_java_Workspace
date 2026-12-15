package com.collection.iterator;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Driver13 {
	public static void main(String[] args) {
		Map<String, Integer> map = new HashMap<String, Integer>();
		map.put("Kamdev", 54541);
		map.put("Rana", 54541);
		map.put("Sonu", 54541);
		map.put("Yadav", 54541);
		
		Set<Entry<String, Integer>> set = map.entrySet();
		Iterator<Entry<String, Integer>> itr = set.iterator();
		while (itr.hasNext()) {
			Entry<String, Integer> entry = itr.next();
			
			System.out.println(entry.getKey()+" "+entry.getValue());
			
		}
	}

}
