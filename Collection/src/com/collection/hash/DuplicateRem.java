package com.collection.hash;

import java.util.ArrayList;
import java.util.HashSet;

public class DuplicateRem {
	public static void main(String[] args) {
		
		ArrayList<Integer> list = new ArrayList<>();

		list.add(10);
		list.add(20);
		list.add(10);
		list.add(30);
		list.add(20);
		System.out.println(list);
		
		HashSet<Integer> set = new HashSet<Integer>(list);
		System.out.println(set);
		}

}
