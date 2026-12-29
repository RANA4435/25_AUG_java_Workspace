package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StartWiths {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Mohan","Rohan","Sohan","Mahendra");
		
		boolean result=  list.stream().anyMatch(s->s.startsWith("M"));
		System.out.println(result);
	}

}
