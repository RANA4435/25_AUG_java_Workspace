package com.collection.hash1;

import java.util.HashSet;
import java.util.Set;

public class Driver1 {
	public static void main(String[] args) {
		Employees emp1 = new Employees("Kamdev");
		Employees emp2 = new Employees("Kamdev");
		
		System.out.println(emp1.equals(emp2));
		
		Set<Employees> set = new HashSet<Employees>();
		set.add(emp1);
		set.add(emp2);
		System.out.println(set.size());
		
	}

}
class Employees {
	String name;

	public Employees(String name) {
		super();
		this.name = name;
	}
	
	@Override
	public boolean equals(Object emp2) {
		Employees emp = (Employees) emp2;
		boolean result = emp.name.equals(this.name);
		return result;
	}
	public int hashCode() {
		int hash = this.name.hashCode();
		return hash;
	}
	
}

