package com.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AllOp {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<Integer>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		list.add(10);
		
		List<Integer> stream = list.stream().filter(c->c>=20).sorted().distinct().map(c->c*2).skip(2).collect(Collectors.toList());
		System.out.println(stream);
		
		
	}

}
