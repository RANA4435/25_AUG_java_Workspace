package com.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver2 {

	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Ranchi");
		list.add("Hazaribagh");
		list.add("Telaiya");
		list.add("Barhi");
		list.add("Bokaro");
		list.add("Giridih");
		
		Stream<String> stream = list.stream();
		
		Stream<String> tranforme = list.stream().filter(c->c.startsWith("B"));
		
		List<String> store = tranforme.collect(Collectors.toList());
		
		System.out.println(store);
	}

}
