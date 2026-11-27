
package com.collection1;

import java.util.ArrayList;

public class Reverse1 {

	public static void main(String[] args) {

		ArrayList<Integer> list = new ArrayList<>();

		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);

		int left = 0;
		int right = list.size() - 1;

		while (left < right) {

			int rev = list.get(left);

			list.set(left, list.get(right));

			list.set(right, rev);

			left++;
			right--;
		}

		System.out.println(list);
	}
}
