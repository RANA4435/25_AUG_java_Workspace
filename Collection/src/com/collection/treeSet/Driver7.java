package com.collection.treeSet;

import java.util.Set;
import java.util.TreeSet;

class Arranging implements Comparable<Arranging>{
	String id;
	String name;
	public Arranging(String id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	@Override
	public int compareTo(Arranging o) {
		// TODO Auto-generated method stub
		return this.id.compareTo(o.id);
	}
	
}

public class Driver7 {
	public static void main(String[] args) {
		
		Arranging arrange  = new Arranging("KL56e3", "Kamdev");
		Arranging arrange1 = new Arranging("KD9847", "Kamdev");
		Arranging arrange2 = new Arranging("RJ654", "Kamdev");
		Arranging arrange3 = new Arranging("SK8648", "Kamdev");
		
		Set<Arranging> set = new TreeSet<Arranging>();
		set.add(arrange);
		set.add(arrange1);
		set.add(arrange2);
		set.add(arrange3);
		
		for (Arranging arranging : set) {
			System.out.println(arranging.id);
		}
		
	}

}
