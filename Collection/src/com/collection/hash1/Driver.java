package com.collection.hash1;

import java.util.HashSet;
import java.util.Set;

public class Driver {
	public static void main(String[] args) {
		Employee emp1 = new Employee("Kamdev");
		Employee emp2 = new Employee("Kamdev");

		System.out.println(emp1.equals(emp2));// because now it is checking the references
		Set<Employee> set = new HashSet<Employee>();
		set.add(emp1);
		set.add(emp2);
		System.out.println(set.size());// it will give you the size 2 just because the method is not Override

	}

}

class Employee {
	String name;

	public Employee(String name) {
		super();
		this.name = name;
	}
	@Override
	public boolean equals(Object e2) {
		Employee emp2= (Employee) e2;
		boolean result = emp2.name.equals(this.name);
		return result;
	}
	@Override
	public int hashCode() {
		int hash=this.name.hashCode();
		return hash;
	}

}
