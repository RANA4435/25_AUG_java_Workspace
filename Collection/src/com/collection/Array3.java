package com.collection;

import java.util.ArrayList;

public class Array3 {
	public static void main(String[] args) {
		
		ArrayList<Integer>kk = new ArrayList<Integer>();
		kk.add(30);
		kk.add(100);
		kk.add(20);
		kk.add(10);
		kk.add(3000);
		
		int max=kk.get(0);
		
		for(int i =1;i<kk.size();i++) {
			if(kk.get(i)>max) {
				max=kk.get(i);
			}
		}
		System.out.println("Print the value="+max);
	}

}
