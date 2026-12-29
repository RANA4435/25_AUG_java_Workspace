package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Checks {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10, 20, 30, 40, 50, 60);
		
	Optional<Integer> result =	list.stream().filter(i->i>25).findFirst();
	System.out.println(result.get());
	
	 Optional<Integer> results= list.stream().filter(i->i>40).findAny();
	 System.out.println(results);
	}

}
