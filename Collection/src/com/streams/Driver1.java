package com.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
  // Task : To find the city letter that starts with B
public class Driver1 {
    public static void main(String[] args) {
    	// Storage
		List<String> list = new ArrayList<String>();
		list.add("BlR");
		list.add("Mysore");
		list.add("Ranchi");
		list.add("Delhi");
		list.add("Bombai");
		list.add("Jaipur");
		
		
		//Processing
		//Converting collection into stream API
		Stream<String> stream = list.stream();
		// USing the filter to get the value
		Stream<String> transformedStream = list.stream().filter(city->city.startsWith("B"));
		
		//We need to store the value for to collect it
		List<String> result = transformedStream.collect(Collectors.toList());
		
		System.out.println(result);
		
	}
}
