package com.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Maximum {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10, 20, 60, 4, 636, 50);
		
	   Integer result=	list.stream().max(Comparator.naturalOrder()).get();
	   System.out.println(result);
	}

}
