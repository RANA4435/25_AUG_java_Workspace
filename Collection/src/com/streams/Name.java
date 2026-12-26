package com.streams;

import java.util.Arrays;
import java.util.List;

public class Name {
	public static void main(String[] args) {
		List<String> customers = Arrays.asList("Amit", "Rahul", "Ankit", "Pawan", "Arjun", "Rohit");
		customers.stream().filter(n->n.startsWith("A")).forEach(k->System.out.println(k));
	}

}
