package com.collection.map;

import java.util.HashMap;
import java.util.Map;

public class Retrieve {
	public static void main(String[] args) {
		Map<String, String> map = new HashMap<String, String>();
		map.put("KA", "Bangaloere");
		map.put("GOA", "Panji");
		
		System.out.println(map.get("KA"));
	}

}
