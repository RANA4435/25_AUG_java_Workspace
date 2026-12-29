package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Groupings1 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Ranchi","Haxaribagh","Barhi","Beladohar");
		
	 Map<Object, List<String>> result=	list.stream().collect(Collectors.groupingBy(n->n.length()));
	 System.out.println(result);
	}

}
