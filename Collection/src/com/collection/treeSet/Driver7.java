
package com.collection.treeSet;

import java.util.Set;
import java.util.TreeSet;

class Arranging implements Comparable<Arranging> {

	String id;
	String name;

	public Arranging(String id, String name) {
		this.id = id;
		this.name = name;
	}

	@Override
	public int compareTo(Arranging o) {

		// First compare IDs
		int result = this.id.compareTo(o.id);

		// If IDs are equal, compare names
		if (result == 0) {
			return this.name.compareTo(o.name);
		}

		return result;
	}
}

public class Driver7 {

	public static void main(String[] args) {

		Arranging arrange = new Arranging("KL56e3", "Kamdev");
		Arranging arrange1 = new Arranging("KD9847", "Rahul");
		Arranging arrange2 = new Arranging("RJ654", "Amit");
		Arranging arrange3 = new Arranging("SK8648", "Ravi");

		// Same ID, different names
		Arranging arrange4 = new Arranging("KL56e3", "Amit");

		Set<Arranging> set = new TreeSet<>();

		set.add(arrange);
		set.add(arrange1);
		set.add(arrange2);
		set.add(arrange3);
		set.add(arrange4);

		for (Arranging arranging : set) {
			System.out.println(arranging.id + " " + arranging.name);
		}
	}
}
