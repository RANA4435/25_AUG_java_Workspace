package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Sorted1 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10,20,50,30,40);
		
		Stream<Integer> stream = list.stream();
		
		 stream.sorted().map(c->c).forEach(n->System.out.println(n));
	}

}
