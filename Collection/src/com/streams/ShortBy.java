package com.streams;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ShortBy {
	public static void main(String[] args) {
		List<String> list = 	Arrays.asList("Surat","Chandigarh","Manali","Coorg","Surat");
		
		
		Set<String> set = new HashSet<String>();
		
		
		list.stream().filter(k-> !set.add(k)).distinct().forEach(n->System.out.println(n));
		
		
		list.stream().sorted((a,b)->a.length()-b.length()).forEach(m->System.out.println(m));
	}

}
