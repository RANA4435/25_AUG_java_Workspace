
package com.collection.practice;

import java.util.ArrayList;
import java.util.HashSet;

public class Duplicate {

	public static void main(String[] args) {

		ArrayList<String> list = new ArrayList<>();

		list.add("Asish");
		list.add("Asish");
		list.add("Satish");
		list.add("Suraj");
		list.add("Ankit");
		list.add("Ankit");

		HashSet<String> set = new HashSet<>();

		for (String value : list) {

			if (!set.add(value)) {
				System.out.println("Duplicate: " + value);
			}
		}
	}
}
