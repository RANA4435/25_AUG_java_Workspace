package com.collection;

import java.util.ArrayList;

public class RemoveReplace {
	public static void main(String[] args) {
		
		ArrayList<Integer>kk = new ArrayList<Integer>();
		kk.add(10);
		kk.add(20);
		kk.add(30);
		kk.add(40);
		kk.add(50);
		//just removing the value using the index
		System.out.println("Using the get ="+kk.remove(0));
		//just removing the values using the Integer.valueOf
		System.out.println("Using the get ="+kk.remove(Integer.valueOf(40)));
		//Printing the values after doing some performance
		System.out.println("Print the values now="+kk);
	}

}
