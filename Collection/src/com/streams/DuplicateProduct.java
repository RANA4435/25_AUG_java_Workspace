package com.streams;

import java.util.Arrays;
import java.util.List;

public class DuplicateProduct {
	public static void main(String[] args) {
		List<String> products = Arrays.asList("Laptop", "Mobile", "Tablet", "Laptop", "Mobile");
	    products.stream().distinct().forEach(k->System.out.println(k));
	}

}
