package com.streams;

import java.util.Arrays;
import java.util.List;

public class Filter {
	public static void main(String[] args) {
		List<List<Integer>> list = Arrays.asList(Arrays.asList(10, 20, 30), Arrays.asList(40, 50, 60),
				Arrays.asList(70, 80, 90));
		
		list.stream().flatMap(lists->lists.stream()).filter(i->i%2==0).forEach(s->System.out.println(s));
	}

}
