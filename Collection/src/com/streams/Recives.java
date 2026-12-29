package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

class Management {

	int id;
	String name;
	int salary;

	public Management(int id, String name, int salary) {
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
		return "Salary: " + salary; // + ", Name: " + name + ", Salary: " + salary;
	}
}

public class Recives {

	public static void main(String[] args) {

		Management man = new Management(1, "Kamdev", 2000);
		Management man1 = new Management(2, "Satish", 3000);
		Management man2 = new Management(3, "Sanjay", 4000);
		Management man3 = new Management(4, "Badal", 5000);
		Management man4 = new Management(5, "Bipin", 8000);

		List<Management> list = Arrays.asList(man, man1, man2, man3, man4);
		
		System.out.println("To Find the Highest Salary In the Given List is:");

		Optional<Management> result = list.stream().sorted((a, b) -> Integer.compare(b.getSalary(), a.getSalary()))
				.limit(1).findFirst();

		System.out.println(result.get());
		
		
	}
}