package com.collection.treeSet;

import java.util.Set;
import java.util.TreeSet;

class Employe implements Comparable<Employe> {
	String name;
	String id;

	public Employe(String name, String id) {
		super();
		this.name = name;
		this.id = id;
	}

	@Override
	public int compareTo(Employe o) {

		int result = this.name.compareTo(o.name);

		if (result == 0) {
			return this.id.compareTo(o.id);
		}

		return result;
	}

}

public class Example {
	public static void main(String[] args) {
		Employe emp = new Employe("Kamdev", "KD123");
		Employe emp1 = new Employe("Ram", "RD7653");
		Employe emp2 = new Employe("Shyam", "SD6563");

		Set<Employe> set = new TreeSet<Employe>();
		set.add(emp);
		set.add(emp1);
		set.add(emp2);

		for (Employe employee : set) {
			System.out.println(employee.name);
		}

	}

}
