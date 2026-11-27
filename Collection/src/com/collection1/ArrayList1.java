
package com.collection1;

import java.util.ArrayList;

public class ArrayList1 {

	public static void main(String[] args) {

		int totalElement = Integer.parseInt(args[0]);

		ArrayList<String> list = new ArrayList<>();

		for (int i = 0; i < totalElement; i++) {

			list.add("Some Elements " + i);

		}

		System.out.println(list);

		System.out.println("Size of the ArrayList: " + list.size());
	}
}
