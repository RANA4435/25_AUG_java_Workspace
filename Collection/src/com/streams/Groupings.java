package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Groupings {
	public static void main(String[] args) {
	       List<String> input= Arrays.asList("Gujarat","Surat","Karnataka","Bangalore");
	       
	     Map<Object, List<String>> result=  input.stream().collect(Collectors.groupingBy(k->k.length() ));
	     System.out.println(result);

	}

}
