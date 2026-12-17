package com.thread;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Driver {
	public static void main(String[] args) {
		// 200 threads are reading + trs1 are trying to update
		// 20k products(customer and reseller)
		Map<String, Integer> productPriceMap = new HashMap<String, Integer>();
		productPriceMap.put("Iphone18", new Integer(18000));
		productPriceMap.put("Samsung", new Integer(17000));
		productPriceMap.put("Vivo", new Integer(19000));
		productPriceMap.put("Realme", new Integer(10000));

		// Reading get(ProductKey)....>Customer thread t1
		// Writing--->Reseller-->put(productKey and newPrice)

		Map<String, Integer> mapSync = Collections.synchronizedMap(productPriceMap);
		mapSync.put("Iphone18", new Integer(180000));// Updating price

		mapSync.get("Iphone18");// Hold till price is update and once Updated
		
		System.out.println(mapSync);
	}

}
