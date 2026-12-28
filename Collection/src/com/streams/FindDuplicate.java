package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.Iterator;
import java.util.stream.Collectors;

public class FindDuplicate {

	public static void main(String[] args) {

		List<String> list = Arrays.asList("HR", "IT", "SALES", "IT", "SALES");
		
		
  		Set<String> set = new HashSet<>();

//			for(String city:list) {
//				boolean isAdded=set.add(city);
//				if(isAdded==false) {
//					System.out.println(city);
//				}
//				
//			}

		
		  List<String> result = list.stream() .filter(element -> !set.add(element))
		  .distinct() .collect(Collectors.toList());
		 
  		
  	
  	//	System.out.println(result);

		System.out.println(result);
	}
}