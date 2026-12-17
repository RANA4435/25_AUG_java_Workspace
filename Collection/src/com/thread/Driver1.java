package com.thread;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Driver1 {
	public static void main(String[] args) {
		Map<String, Integer> mapPrice = new HashMap<String, Integer>();
		mapPrice.put("Iphone17", 120000);
		mapPrice.put("Samsung", 100000);
		mapPrice.put("LG", 140000);
		mapPrice.put("Vivo", 160000);
		
		
		
		
		Map<String, Integer> mapSync = Collections.synchronizedMap(mapPrice);
		mapSync.put("Suit", 179830973);
		mapSync.get("Iphone17");
		
		
		
		System.out.println(mapSync);
	}

}
