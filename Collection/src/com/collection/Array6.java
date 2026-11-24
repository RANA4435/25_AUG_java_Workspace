package com.collection;

import java.util.ArrayList;

public class Array6 {
	public static void main(String[] args) {
		
		ArrayList<Integer>kk = new ArrayList<Integer>();
		
		kk.add(10);
		kk.add(8);
		kk.add(3);
		kk.add(6);
		kk.add(100);
		
		//retrieving the first Element
		int first=kk.get(0);
		
		//retrieving the last Element
		int last=kk.get(kk.size()-1);
		
		
		System.out.println("The first Element="+first);
		System.out.println("The last Elements ="+last);
		
	}

}
