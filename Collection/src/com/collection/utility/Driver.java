package com.collection.utility;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Driver {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<Integer>();
		list.add(10);
		list.add(5);
		list.add(3);
		list.add(40);
		
		Collections.sort(list);
		System.out.println(list);
		
		Collections.reverse(list);
		System.out.println(list);
		
		Collections.shuffle(list);
		System.out.println(list);
		
		Collections.max(list);
		System.out.println(list);
		
		
		
		System.out.println("......................");
		
		Collections.unmodifiableCollection(list);
		System.out.println(list);
		
		
		
	}

}
