package com.collection.map;

import java.util.HashMap;
import java.util.Map;

public class Country {
	public static void main(String[] args) {
		// it allows to store the Unique Keys and can store multiple null values
		// And allows only one null values
		Map<String, String> map = new HashMap<String, String>();
		map.put("KA", "Bangalore");
		map.put("JH", "Ranchhi");
		map.put("GOA", "Panji");
		map.put("Gujarat", "Gandhinagar");
		map.put("Maharastra", "Mumbai");

		System.out.println(map);
	}

}
