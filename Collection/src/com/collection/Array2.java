package com.collection;

import java.util.ArrayList;

public class Array2 {
	public static void main(String[] args) {
		 
		ArrayList<Integer> kk =  new ArrayList<Integer>();
		kk.add(10);
		kk.add(50);
		kk.add(20);
		kk.add(80);
		kk.add(30);
		
		int max=kk.get(0);
		
		for(int i=1;i<kk.size() ;i++) {
			
			if(kk.get(i) > max)
			{
				max=kk.get(i);
			}
			
		}

		System.out.println("Finding the largest Number of the array = " + max);
		
	
	}

}
