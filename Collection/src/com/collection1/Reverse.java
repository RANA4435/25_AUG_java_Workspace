package com.collection1;

import java.util.ArrayList;

public class Reverse {
	public static void main(String[] args) {
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		
		int left=0;
		int right=list.size()-1;
		while(left<right) {
			int temp=list.get(left);
			list.set(left, list.get(right));
			list.set(right, temp);
			
			left++;
			right--;
		}
		System.out.println("Valuse are :"+list);
	}

}
