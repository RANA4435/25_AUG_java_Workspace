package com.collection.treeSet;

import java.util.Set;
import java.util.TreeSet;

class Employees implements Comparable<Employees> {
	String name;
	String empID;

	public Employees(String name, String empID) {
		super();
		this.name = name;
		this.empID = empID;
	}

	@Override
	public int compareTo(Employees o) {

		return this.name.compareTo(o.name) + this.empID.compareTo(o.empID);
	}

}

public class Driver2 {
	public static void main(String[] args) {
		Set<Employees> set = new TreeSet<Employees>();
		set.add(new Employees("kamdev", "KD123"));
		set.add(new Employees("rohit", "KD13"));

		for (Employees employees : set) {
			System.out.println(employees.name);
		}

		System.out.println(set.size());

	}

}
