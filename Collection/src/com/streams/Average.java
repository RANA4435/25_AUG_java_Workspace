package com.streams;

import java.util.Arrays;
import java.util.List;

public class Average {
	public static void main(String[] args) {
		List<Integer> marks = Arrays.asList(70, 80, 90, 60, 100);
		
		Double result= marks.stream().mapToInt(m->m).average().orElse(0.0);
		System.out.println(result);
	}

}
