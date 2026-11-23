package com.collection;

import java.util.ArrayList;

public class Array4 {

	public static void main(String[] args) {

		ArrayList<Integer> kl = new ArrayList<Integer>();

		kl.add(10);
		kl.add(200);
		kl.add(1);
		kl.add(5);
		kl.add(7);

		int min = kl.get(0);

		for (int i = 1; i < kl.size(); i++) {

			if (kl.get(i) < min) {
				min = kl.get(i);
			}
		}

		System.out.println("Print the lowest value = " + min);
	}
}