package com.collection;

import java.util.ArrayList;

public class Array5 {
	public static void main(String[] args) {
		
		ArrayList<Integer>kk = new ArrayList<Integer>();
		kk.add(10);
		kk.add(52);
		kk.add(6);
		kk.add(9);
		kk.add(1);
		
		int max=kk.get(0);
		int min = kk.get(0);
		
		
		for(int i =0; i<kk.size(); i++) {
			if(kk.get(i)>max) {
				max = kk.get(i);
			}
			if(kk.get(i)<min) {
				min = kk.get(i);
			}
		}
		
		System.err.println(max);
		System.err.println(min);
		System.out.println(kk.size());
	}

}
