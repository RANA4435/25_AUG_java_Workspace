package com.streams;

import java.util.Arrays;
import java.util.List;

public class Ascending {
	public static void main(String[] args) {
       List<String> input= Arrays.asList("Gujarat","Surat","Karnataka","Bangalore");
       
       input.stream().distinct().sorted((a,b)->a.length()-b.length()).forEach(k->System.out.println(k));
	}

}
