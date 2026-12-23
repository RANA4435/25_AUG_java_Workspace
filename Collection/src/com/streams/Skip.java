package com.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Skip {
	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Kamdev");
		list.add("Satish");
		list.add("Suraj");
		list.add("Sunil");
		list.add("Sameer");
		
		//Convert it into the stream
		Stream<String> stream = list.stream();
		
		Stream<String> transformSkip = stream.skip(1);
		
		List<String> result = transformSkip.collect(Collectors.toList());
		
		System.err.println(result);
	}

}
