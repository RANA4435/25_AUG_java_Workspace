package com.streams;

import java.util.Arrays;
import java.util.List;

public class Count {
	public static void main(String[] args) {
		List<String> departments = Arrays.asList("IT", "HR", "IT", "Finance", "IT", "Sales", "HR");
		 long  result=   departments.stream().filter(i->i.startsWith("IT")).count();
		 
		 System.out.println(result);
	}

}
