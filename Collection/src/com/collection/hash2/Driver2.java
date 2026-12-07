package com.collection.hash2;

import java.util.HashSet;
import java.util.Set;

public class Driver2 {
	public static void main(String[] args) {
		
		Link link1 = new Link("Kamdev", "Barhi");
		Link link2 = new Link("Kamdev", "Barhi");
		
		
		System.out.println(link1.equals(link2));
		
		Set<Link> set = new HashSet<Link>();
		set.add(link1);
		set.add(link2);
		System.out.println(set.size());
	}

}
