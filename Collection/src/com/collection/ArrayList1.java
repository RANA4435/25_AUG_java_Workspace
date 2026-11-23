package com.collection;

import java.util.ArrayList;

public class ArrayList1 {
	public static void main(String[] args) {
		// in the array list it is allowing the (Order , Duplicate and the null value to store it)
		// it has two types 1.ArrayList and the second one is LinkedList
		//creating an  object of the array List
		
		ArrayList<String> acc = new ArrayList<String>();
		
		
		// from here the logic part is started
		
		acc.add("kamdev");
		acc.add("Ram");
		acc.add("Rahul");
		acc.add("kamdev");
		acc.add(null);
		acc.add(null);
		// Read from  the container /arrayList
		
		System.out.println("Display all the values="+acc);
	}

}
