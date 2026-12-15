package com.collection.iterator;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import com.collection.practice.Iter;

public class Driver8 {
	public static void main(String[] args) {
		Map<String, String> map = new HashMap<String, String>();
		map.put("Kamdev", "Rana");
		map.put("Shravan", "Kumar");
		map.put("Pramod", "ji");
		map.put("Ravan", "Dashanand");
		
		Set<Entry<String, String>> set = map.entrySet();
		Iterator<Entry<String, String>> itr = set.iterator();
		while (itr.hasNext()) {
			Entry<String, String> entry = itr.next();
			
			System.out.println(entry.getKey()+" "+entry.getValue());
			
		}
	}

}
