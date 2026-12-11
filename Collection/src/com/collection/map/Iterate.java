package com.collection.map;

import java.util.HashMap;
import java.util.Map;

public class Iterate {
	public static void main(String[] args) {
		Map<String, String> map = new HashMap<String, String>();
		map.put("Rubain", "Khan");
		map.put("Pinky", "Yadav");
		map.put("Divyanka", "Raj");
		map.put("Pawan", "Yadav");

//		System.out.println(map);
//		System.out.println(map.get("Kamdev"));
//		System.out.println(map.containsKey("Rubain"));
//		System.out.println(map.containsValue("Khan"));
//		
//		System.out.println(map.entrySet());

		for (Map.Entry<String, String> entry : map.entrySet()) {

			System.out.println("Key: " + entry.getKey());
			System.out.println("Value: " + entry.getValue());

			System.out.println("----------------");
		}
	}

}
