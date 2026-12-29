
package com.streams;

import java.util.Arrays;
import java.util.List;

class Employeed {

	int id;
	String name;
	int salary;

	public Employeed(int id, String name, int salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public int getSalary() {
		return salary;
	}
}

public class HighestSalarys {

	public static void main(String[] args) {

		Employeed emp1 = new Employeed(1, "Kamdev", 12000);
		Employeed emp2 = new Employeed(2, "Suraj", 8000);
		Employeed emp3 = new Employeed(3, "Satish", 2000);
		Employeed emp4 = new Employeed(4, "Sanjay", 5000);
		Employeed emp5 = new Employeed(5, "Sandeep", 9000);

		List<Employeed> list = Arrays.asList(emp1, emp2, emp3, emp4, emp5);

		// Find the highest and second-highest salary

		list.stream().sorted((a, b) -> Integer.compare(b.getSalary(), a.getSalary())).limit(2)
				.forEach(e -> System.out.println(e.getName() + " : " + e.getSalary()));
	}
}
