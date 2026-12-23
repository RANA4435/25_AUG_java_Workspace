package com.streams;

import java.awt.datatransfer.Transferable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Map {

	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Kamdev");
		list.add("Suraj");
		list.add("Satish");
		list.add("Dilip");
		list.add("Ajay");
		list.add("Sunil");
		
		Stream<String> stream = list.stream();
		
		Stream<String> tranform = stream.map(c->c.toLowerCase());
		
		List<String> result = tranform.collect(Collectors.toList());
		
		System.out.println(result);
	}
}
