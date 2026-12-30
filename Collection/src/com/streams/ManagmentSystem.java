
package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employees1 {

	int id;
	String name;
	double salary;

	public Employees1(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Salary: " + salary + ", Name: " + name;
	}
}

public class ManagmentSystem {

	public static void main(String[] args) {

		List<Employees1> employees = Arrays.asList(new Employees1(1, "Rahul", 45000), new Employees1(2, "Amit", 65000),
				new Employees1(3, "Priya", 75000), new Employees1(4, "Sneha", 35000), new Employees1(5, "Karan", 55000),
				new Employees1(6, "Neha", 40000));

		Map<Boolean, List<Employees1>> result = employees.stream()
				.collect(Collectors.partitioningBy(w -> w.salary > 50000));

		java.lang.System.out.println(result);
	}
}
