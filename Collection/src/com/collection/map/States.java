package com.collection.map;

import java.util.HashMap;
import java.util.Map;

public class States {
	public static void main(String[] args) {
		Map<String, String> map = new HashMap<String, String>();
		map.put("RJ", "Jaipur");
		map.put("Gj", "Gandhinagar");
		map.put("JH", "Ranchi");
		map.put("BR", "PAtna");
		map.put("GOA", "Jaipur");

		System.out.println(map);
	}

}
