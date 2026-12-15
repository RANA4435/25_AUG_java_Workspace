package com.collection.iterator;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Driver12 {
	public static void main(String[] args) {
		Map<String, String> map = new HashMap<String, String>();
		map.put("Kamdev", "Rana");
		map.put("Pawan", "Yadav");
		map.put("Suraj", "Rana");
		map.put("Dilip", "Yadav");

		Set<Entry<String, String>> set = map.entrySet();
		Iterator<Entry<String, String>> itr = set.iterator();
		while (itr.hasNext()) {
			Entry<String, String> entry = itr.next();

			System.out.println(entry.getKey() + " " + entry.getValue());
		}

	}

}
