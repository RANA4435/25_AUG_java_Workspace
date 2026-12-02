package com.collection.hash;

import java.util.HashSet;

class Vimal{
	void driver() {
		System.out.println("Aap sab kaise ho");
	}
}

public class Application1 {
	private static int spreadHash;

	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
		set.add("Kamdev");
		set.add("Rahul");
		set.add("Roshan");
		set.add("Hiraman");
		
		System.err.println(set);
		
		String name = "Kamdev";
		String name1 = "Kamdev";
		
		int hash = name.hashCode();
		int hash1 = name1.hashCode();
		
		System.out.println(hash);
		System.out.println(hash1);
		
		Vimal v = new Vimal();
		Vimal v1 = new Vimal();
		
		int hash2 = v.hashCode();
		int hash3 = v1.hashCode();
		
		System.out.println(hash2);
		System.out.println(hash3);
		
		String elements = "Kamdev";
		int hash4 = elements.hashCode();
		System.out.println(hash4);
		
		
		int spraedHash = hash^(hash>>>16);
		int index = spreadHash & 15;
		System.out.println(index);
		
//		
	}

}
