package com.collection;

import java.util.ArrayList;

public class IndexAndLast {
	public static void main(String[] args) {
		ArrayList<Integer>kk = new ArrayList<Integer>();
		kk.add(10);
		kk.add(20);
		kk.add(30);
		kk.add(10);
		kk.add(50);
		
		System.out.println("Printing the first Occurrence ="+kk.indexOf(10));
		System.out.println("Printing the first Occurrence ="+kk.lastIndexOf(10));
		
	}

}
