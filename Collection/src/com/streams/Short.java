package com.streams;

import java.util.Arrays;
import java.util.List;

public class Short {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(9000,65000,45000,12000,56436873,79990);
		
		 Integer result=list.stream().distinct().sorted((a,b)->Integer.compare(b, a)).skip(1).findFirst().orElse(null);
		 System.out.println(result);
	}

}
