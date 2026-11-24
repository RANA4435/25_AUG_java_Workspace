package com.collection;

import java.util.ArrayList;
import java.util.Collections;

public class Sorting {

	public static void main(String[] args) {

		ArrayList<Integer> kk = new ArrayList<Integer>();

		kk.add(10);
		kk.add(3);
		kk.add(15);
		kk.add(1);
		kk.add(7);

		System.out.println("Before Sorting = " + kk);

		kk.sort(null);

		System.out.println("After Sorting = " + kk);
	}
}