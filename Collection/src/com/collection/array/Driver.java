package com.collection.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Driver {
	public static void main(String[] args) {
		//Normal ArrayList 
		//
		List<String> list = new ArrayList<String>();
		list.add("Ranchi");
		list.add("Hazaribagh");
		System.out.println(list);

		// Creating through the arrays
		List<String> list1 = Arrays.asList("BLR", "RNC", "DL");// This list is fixed in size we can just replace the
																// elements by their index
		// list1.add("Jamshedpur");//we can not add in it
		
		
		list1.set(1, "Jharkhand");
		System.out.println(list1);
		
		
		//
		
		List<String> unmodifiableList  = Collections.unmodifiableList(null);//we can read only 
		//we can not modify it
		unmodifiableList.set(0, "Something");
		
	}

}
