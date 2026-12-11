package com.collection.map;

import java.util.HashMap;
import java.util.Map;

public class Contrains {
	public static void main(String[] args) {
		Map<String, String> map = new HashMap<String, String>();
		map.put("KA", "Bangalore");
		map.put("JH", "Ranchi");
		
		System.out.println(map.containsKey("KA"));
		
		System.out.println(map.containsValue("Ranchi"));
	}

}
