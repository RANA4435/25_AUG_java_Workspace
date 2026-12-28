package com.streams;

import java.util.Arrays;
import java.util.List;

public class Counts {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("HR","IT","SALES","IT");
		
		  long Long =list.stream().filter(k->k.startsWith("IT")).count();
		  System.out.println(Long);
		}

}
