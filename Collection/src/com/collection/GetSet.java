package com.collection;

import java.util.ArrayList;

public class GetSet {
	public static void main(String[] args) {
		
		ArrayList<Integer>kk = new ArrayList<Integer>();
		kk.add(10);
		kk.add(20);
		kk.add(30);
		kk.add(40);
		kk.add(50);
		System.out.println("Using the get ="+kk.get(0));
		System.out.println("Using the set="+kk.set(1, 5));
		System.out.println("Print the values now="+kk);
	}

}
