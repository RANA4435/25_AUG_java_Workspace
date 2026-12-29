package com.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Max {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10,20,60,4,636);
		
	Integer result=	list.stream().max(Comparator.naturalOrder()).get();
	System.out.println("Max Is:"+result);
	
	System.out.println("The Min Value is ........................!!");
	
   Integer results=	list.stream().min(Comparator.naturalOrder()).get();
   System.out.println("Min is:"+results);
	}

}
