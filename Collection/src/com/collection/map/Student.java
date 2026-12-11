package com.collection.map;

import java.util.HashMap;
import java.util.Map;

public class Student {
	public static void main(String[] args) {
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("Kamdev", "Rana");
		map.put("Suarj", "Yadav");
		map.put("Pawan", "Yadav");
		map.put("Pinky", "Yadav");
		map.put("Rubain", "Khan");
		
		System.out.println(map);
		
		
		System.out.println(map.keySet());
		System.out.println(map.values());
		System.out.println(map.entrySet());
	}

}
