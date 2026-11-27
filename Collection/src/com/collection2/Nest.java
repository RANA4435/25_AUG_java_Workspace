package com.collection2;

import java.util.ArrayList;

public class Nest {
	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<String>();
		list.add("kamdev");
		list.add("Rana");

		ArrayList<String> list1 = new ArrayList<String>(list);
		list1.add("Rohan");

		System.out.println(list1);

	}

}
