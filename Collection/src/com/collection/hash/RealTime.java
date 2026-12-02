package com.collection.hash;

import java.util.HashSet;

public class RealTime {
	public static void main(String[] args) {
		HashSet<String> list = new HashSet<String>();
		list.add("kamdevrana61@gmail.com");
		list.add("ranavijay@gmail.com");
		list.add("sadhu@gmail.com");
		
		String newEmail="salman@gmail.com";
		
		if(list.add(newEmail)) {
			System.out.println("Are allowed to Login ");
		}else {
			System.out.println("This Emails is Already Exist:");
		}
	}

}
