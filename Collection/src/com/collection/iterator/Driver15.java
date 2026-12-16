package com.collection.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;

public class Driver15 {
	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Kamdev");
		list.add("Pawan");
		list.add("Satish");
		list.add("suraj");
		
		
		Iterator<String> itr = list.iterator();
		while (itr.hasNext()) {
			String element =  itr.next();
			System.out.println(element);
		}
		
		// listIterator for the forward traversal
		
		System.out.println(".................... forward Traversal");
		
		ListIterator<String> list1 = list.listIterator();
		while (list1.hasNext()) {
			String string = (String) list1.next();
			System.out.println(string);
		}
		
		System.out.println(".......... for Backward traversal");
		
		ListIterator<String> list2 = list.listIterator(list.size());
		while (list2.hasPrevious()) {
			String string = (String) list2.previous();
			System.out.println(string);
			
		}
		
		System.out.println("....... After using the Spliterator");
		 Spliterator<String> split = list.spliterator();

	        split.forEachRemaining(System.out::println);
	        split.forEachRemaining(System.out::println);
	        split.forEachRemaining(System.out::println);
		
	}

}
