
package com.collection.map;

import java.util.HashMap;
import java.util.Map;

public class Entry {

	public static void main(String[] args) {

		Map<String, String> map = new HashMap<String, String>();

		map.put("Rubain", "Khan");
		map.put("Divyanka", "Raj");
		map.put("Pinky", "Yadav");
		map.put("Pawan", "Yadav");

		for (Map.Entry<String, String> entry : map.entrySet()) {

			System.out.println("Key: " + entry.getKey());

			System.out.println("Value: " + entry.getValue());

			System.out.println("----------------");
		}
	}
}
