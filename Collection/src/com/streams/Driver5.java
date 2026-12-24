package com.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver5 {
	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Kamdev");
		list.add("kaif");
		list.add("Aamir");
		list.add("Pawan");
		list.add("Satish");
		list.add("Sunil");
		list.add("Sandeep");
		list.add("Santosh");
		
		
		//Covert the list into stream
		
		Stream<String> stream = list.stream();
		
		
		Stream<String> tranform = stream.filter(c->c.startsWith("S"));
		
		List<String> result = tranform.collect(Collectors.toList());
		
		System.out.println(result);

		
		
		List<String> stream1 = list.stream().filter(c->c.startsWith("S")).collect(Collectors.toList());
		System.out.println(stream1);
	}

}
