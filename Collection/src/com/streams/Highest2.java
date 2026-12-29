package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Table {

	int id;
	String name;
	int salary;

	public Table(int id, String name, int salary) {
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
		return "ID: " + id + ", Name: " + name + ", Salary: " + salary;
	}
}

public class Highest2 {

	public static void main(String[] args) {

		Table tab = new Table(1, "Huzzur", 900);
		Table tab1 = new Table(2, "Satish", 800);
		Table tab2 = new Table(3, "Pawan", 1100);
		Table tab3 = new Table(4, "Suraj", 1300);

		List<Table> employees = Arrays.asList(tab, tab1, tab2, tab3);

		List<Table> result = employees.stream().sorted((a, b) -> Integer.compare(b.getSalary(), a.getSalary())).limit(2)
				.skip(1).collect(Collectors.toList());

		System.out.println(result);
	}
}