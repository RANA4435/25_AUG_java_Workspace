package com.collection.linkedHash;

import java.util.LinkedHashSet;
import java.util.Set;

public class Driver {
	public static void main(String[] args) {

		Set<String> set = new LinkedHashSet<String>();// it also maintain the uniqueness and maintain the insertion
														// order and allows one null as well

		set.add("BLR");
		set.add("DELHI");
		set.add("RANCHI");
		set.add("LUCKNOW");
		set.add("NOIDA");
		set.add("ASSAM");
		set.add("RAJASTHAN");
		set.add(null);
		set.add(null);

		System.out.println(set);
	}

}
