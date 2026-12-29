package com.streams;

import java.util.Optional;

public class Repeating2 {
	public static void main(String[] args) {
		String name = "Ramayana";
		
	Optional<Character> result=	name.chars().mapToObj(c->(char)c).filter(c->name.indexOf(c)==name.lastIndexOf(c)).findFirst();
	System.out.println(result.get());
	}

}
