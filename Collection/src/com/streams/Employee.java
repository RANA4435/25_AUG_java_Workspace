package com.streams;

import java.util.Arrays;
import java.util.List;

public class Employee {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10000,11000,12378,254356,18000);
		
		list.stream().filter(c->c>12000).forEach(k->System.out.println(k));
	}

}
