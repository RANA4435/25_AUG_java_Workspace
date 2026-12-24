package com.streams;

import java.util.Arrays;
import java.util.List;

public class City {
	public static void main(String[] args) {

		List<List<String>> data = Arrays.asList(Arrays.asList("Bengaluru", "Mumbai", "Delhi", "Chennai"),
				Arrays.asList("Hyderabad", "Kolkata", "Pune", "Jaipur"),
				Arrays.asList("Patna", "Ranchi", "Lucknow", "Bhopal"),
				Arrays.asList("Surat", "Ahmedabad", "Indore", "Nagpur"),
				Arrays.asList("Agra", "Varanasi", "Kochi", "Mysuru"));
		
		System.out.println(data);
		
		//System.out.println(data.stream().flatMap(lists->lists.stream().forEach(s->System.out.println(s)));

		data.stream().flatMap(list -> list.stream()).filter(c -> c.startsWith("B")).forEach(w -> System.out.println(w));
	}
}