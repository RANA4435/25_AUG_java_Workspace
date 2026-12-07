package com.collection.linkedHash;

import java.util.LinkedHashSet;
import java.util.Set;

public class Driver1 {
	public static void main(String[] args) {

		// allows the not allows the duplicates but follows the insertion order and
		// allows one null only
		Set<String> set = new LinkedHashSet<String>();
		set.add(null);
		set.add(null);
		set.add("kamdev");
		set.add("Akash");
		set.add("suraj");
		set.add("satish");
		set.add("sunil");
		set.add("Akash");

		System.out.println(set);

	}

}
