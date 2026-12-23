package com.collection.iterator;

import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Store {

	public static void main(String[] args) {
		//Storage
		List<String> list =new ArrayList<String>();
		list.add("Mysore");
		list.add("Chennai");
		list.add("Hyderabad");
		list.add("Kochi");
		list.add("Mangalore");
		
		//Processing
		for(String City :list) {
			if(City.startsWith("M")) {
				System.out.println(City);
			}
		}
		
		//CONVERTING THE COLLECTION TO STREAM
		
		Stream<String> stream = list.stream();
		
		
		//Transforming  all the elements to lower case
		Stream<String> transformedStream = stream.map(city->city.toLowerCase());
		
		// Applying the filter
		
		//Finding the city that starts with the "m"
		Stream<String> filter = transformedStream.filter(c->c.startsWith("m"));
		
		List<String> result = filter.collect(Collectors.toList());
		
		System.out.println(result);
	}

}
