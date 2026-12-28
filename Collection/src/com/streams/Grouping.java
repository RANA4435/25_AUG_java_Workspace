package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Grouping {
	public static void main(String[] args) {
		List<String> input = Arrays.asList("Goa","GGN","Jaipur","Ranchi","Raipur","Surat");
		Map<Object, List<String>> output= input.stream().collect(Collectors.groupingBy(w->w.length()));
		System.out.println(output);
	}

}
