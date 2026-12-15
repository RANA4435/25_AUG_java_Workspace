package com.collection.iterator;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Driver5 {
	public static void main(String[] args) {
		Set<String> set = new HashSet<String>();
		set.add("Rubain");
		set.add("Pinky");
		set.add("Divyanka");
		set.add("Pawan");
		
		// we can not use the for loop to traverse the elements in hashSet
//		for(int index = 0 ; index<set.size(); index++) {
//			System.out.println(set);
//		}
		
		
		// yes we can use the for each loop in hashSet to achieve the traverse 
		for (String string : set) {
			System.out.println(string);
		}
		
		System.out.println("!!.......................!!");
		
		Iterator<String> itr = set.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
	}

}
