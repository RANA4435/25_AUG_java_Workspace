package com.collection.iterator;

import java.util.ArrayList;
import java.util.List;
import java.util.Spliterator;

public class Split {
	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Kamdev");
		list.add("Pawan");
		list.add("Suraj");
		list.add("Satish");
		
		Spliterator<String> split = list.spliterator();
		split.tryAdvance(System.out::println);
		split.tryAdvance(System.out::println);
	}

}
