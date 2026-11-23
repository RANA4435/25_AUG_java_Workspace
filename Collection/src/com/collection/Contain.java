package com.collection;

import java.util.ArrayList;

public class Contain {
	public static void main(String[] args) {
		
		ArrayList<Integer> kk = new ArrayList<Integer>();
		kk.add(10);
		kk.add(20);
		kk.add(30);
		kk.add(40);
		kk.add(50);
		
		System.out.println("Remove the 30 from  the array list="+kk.remove(2));
		
		System.out.println(kk);
		
		
	}

}
