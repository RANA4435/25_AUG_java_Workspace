package com.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;


// Task to find the name that starts with the alphabet S

public class Driver4 {
	public static void main(String[] args) {
		// Storage
		List<String> list = new ArrayList<String>();
		list.add("Kamdev");
		list.add("Suraj");
		list.add("Satish");
		list.add("Soni");
		list.add("Ajay");
		list.add("Sanjay");
		list.add("Bipin");
		list.add("Dilip");
		
		
		// now we need to convert it into the stream 
		Stream<String> stream = list.stream();
		
		//now put the filter method to find the alpbhabet that starts with S
		Stream<String> tranform = stream.filter(c->c.startsWith("S"));
		
		//After we need to collect stream 
		List<String> result = tranform.collect(Collectors.toList());
		
		
		System.out.println(result);
	}
}
