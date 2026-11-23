package com.collection;

import java.util.ArrayList;

public class Array1 {
	public static void main(String[] args) {
		 
		ArrayList<String> kkr= new ArrayList<String>();
		kkr.add("java");
		kkr.add("Python");
		kkr.add("C++");
		kkr.add("javaScript");
		
		System.out.println("Print the values of the string="+kkr);
		System.out.println("Check whether the String is containing the python or not ="+kkr.contains("Python"));
	}

}
