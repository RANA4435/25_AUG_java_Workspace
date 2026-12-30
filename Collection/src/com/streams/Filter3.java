package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

class Names {
	int id;
	String name;
	int salary;

	public Names(int id, String name, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Salary:" + salary;

	}

}

public class Filter3 {
	public static void main(String[] args) {
		Names n = new Names(1, "Kamdev", 2000);
		Names n1 = new Names(2, "Suraj", 3000);
		Names n2 = new Names(3, "Salman", 1000);
		Names n3 = new Names(4, "Sandeep", 9000);

		List<Names> list = Arrays.asList(n, n1, n2, n3);

		List<Names> result = list.stream().sorted((a, b) -> Integer.compare(b.getSalary(), a.getSalary())).limit(1)
				.collect(Collectors.toList());// This work only when we write the toString

		System.out.println(result);
		// There is Another Approach

		List<Integer> results = list.stream().map(Names::getSalary).sorted((a, b) -> Integer.compare(b, a)).distinct()
				.limit(1).collect(Collectors.toList());
		System.out.println(results);
	}

}
