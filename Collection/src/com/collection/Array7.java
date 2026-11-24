
package com.collection;

import java.util.ArrayList;

public class Array7 {

	public static void main(String[] args) {

		ArrayList<Integer> kk = new ArrayList<Integer>();

		kk.add(10);
		kk.add(20);
		kk.add(30);
		kk.add(40);
		kk.add(50);

		for (int index = 0; index < kk.size(); index++) {

			int current = kk.get(index);

			System.out.println("Print the current index = " + current);
		}
	}
}
