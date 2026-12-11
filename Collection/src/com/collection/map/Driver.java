package com.collection.map;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Driver {
	public static void main(String[] args) {
		// Here we are storing the (Elements/Key)
		// it internally uses the map to store the elements
		Set<String> set = new HashSet<String>();
		set.add("XYZ");

		System.out.println(set);

		// Here we are Storing the (Key/Values)
		// it Internally uses the Hashmap to store the Key and values
		// And one more thing key will be Unique but you can keep the values same
		Map<String, String> map = new HashMap<String, String>();
		map.put("Kamdev", "Rana");
		map.put("Suraj", "Yadav");// this will also get escaped because of the key
		map.put("Dilip", "Yadav");
		map.put("Suraj", "Rana");
		map.put("Ajay", "prasad");
		map.put("Suraj", "Rana1");// this will get updated because its comes later
		map.put("Ajay", "prasad");// This Will get Escaped because duplicate keys are not allowed
        
		//so there will be only four Output
		System.out.println(map);
	}

}
