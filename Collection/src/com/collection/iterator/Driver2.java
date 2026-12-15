package com.collection.iterator;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Driver2 {
	public static void main(String[] args) {
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("KA", "BLR");
		map.put("JH", "RNC");
		map.put("BR", "PTN");
		map.put("RJ", "JPR");
		
		
		//Directly we can not iterate the map so we need to convert it into the set to apply the iterator
		Set<Entry<String, String>> set= map.entrySet();
		Iterator<Entry<String, String>> itr = set.iterator();
		while (itr.hasNext()) {
			Entry<String,String> entry = itr.next();
			System.out.println(entry.getKey()+" "+entry.getValue());
			
		}
	}

}
