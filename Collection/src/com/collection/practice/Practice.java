package com.collection.practice;

import java.util.ArrayList;
import java.util.HashSet;

public class Practice {

	public static void main(String[] args) {

		HashSet<Integer> set = new HashSet<Integer>();
		set.add(1);
		set.add(2);
		set.add(3);
		set.add(4);
		set.add(5);

		System.out.println(set);

		System.out.println("Start of the ArrayList:-.....................!!");

		ArrayList<Integer> list = new ArrayList<>();

		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		list.add(50);

		System.out.println("List: " + list);

		// Finding duplicates
		HashSet<Integer> sets = new HashSet<>();

		for (Integer value : list) {
			if (!sets.add(value)) {
				System.out.println("Duplicate: " + value);
			}
		}

		// Finding minimum
		int min = list.get(0);

		for (Integer val : list) {
			if (val < min) {
				min = val;
			}
		}

		System.out.println("Minimum value: " + min);

		int max = list.get(0);
		for (Integer valu : list) {
			if (valu > max) {
				max = valu;
			}
		}
		System.out.println("The Maximum value is :" + max);

		HashSet<String> lists = new HashSet<>();

		lists.add("kamdevrana61@gmail.com");
		lists.add("mdkaif@gmail.com");
		lists.add("salman@gmail.com");

		String newEmails = "satish@gmail.com";

		if (lists.contains(newEmails)) {
			System.out.println("User is Already logged with this email");
		} else {
			lists.add(newEmails);
			System.out.println("Allowed to login");
		}
	}
}