package com.collection.map;

import java.util.HashMap;
import java.util.Map;

public class Exist {
	public static void main(String[] args) {
		Map<String, String> map = new HashMap<String, String>();
		map.put("Kamdev", "Rana");
		map.put("Pawan", "Yadav");
		map.put("Pawan", "Yadav1");

		System.out.println(map);
	}

}
