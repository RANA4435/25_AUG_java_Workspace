package com.streams;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class NonRepeat1 {
	public static void main(String[] args) {
		String name = "programming";
		
	List<Character> result=	name.chars().mapToObj(k->(char)k).filter(c->name.indexOf(c)!=name.lastIndexOf(c)).distinct().collect(Collectors.toList());
	System.out.println(result);
	}

}
