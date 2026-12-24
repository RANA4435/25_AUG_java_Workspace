	package com.streams;
	
	import java.util.Arrays;
	import java.util.List;
	
	public class SortingOp {
		public static void main(String[] args) {
			List<String> input = Arrays.asList("Bengaluru", "Mumbai", "Delhi", "Chennai", "Hyderabad");
			
			System.out.println(input);
			
			System.out.println("It Automatically sort int the alpbhabetical order");
			
			input.stream().sorted().forEach(k->System.out.println(k));
		}
	
	}
