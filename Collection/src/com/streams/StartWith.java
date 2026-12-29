package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class StartWith {
	public static void main(String[] args) {
		List<String> input = Arrays.asList("Rohit","Mohit");
		
		input.stream().filter(k->k.startsWith("R")).forEach(n->System.out.println(n));
		
	  Optional<String> filtered=	  input.stream().filter(s->s.startsWith("R")).findFirst();
	  
	  System.out.println(filtered.get());
	}

}
