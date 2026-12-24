package com.streams;

import java.util.Arrays;
import java.util.List;

public class Desc {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10,20,40,30,70,50);
		
		list.stream().sorted((a,b)->Integer.compare(a, b)).forEach(v->System.out.println(v));;
	}

}
