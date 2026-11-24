package com.collection;

import java.util.ArrayList;

public class Differ {
	public static void main(String[] args) {
		
		ArrayList<Integer>kk = new ArrayList<Integer>();
		
		kk.add(10);
		kk.add(20);
		kk.add(30);
		kk.add(40);
		kk.add(50);
		
		System.out.println("Adding the Elements in the Array="+kk.add(10));
		System.out.println("Adding the Elements at the index and the Elements at that position=");
		kk.add(1, 2);
		System.out.println("Print the Elements ="+kk);
	}

}
