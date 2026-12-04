package com.collection.hash2;

import java.util.HashSet;
import java.util.Set;

public class Sets {
	public static void main(String[] args) {

		Employee emp1 = new Employee("Sachiv", "36129887217", "phakauli", "Ji");
		Employee emp2 = new Employee("Rinki", "36563565654", "Bazar", "madam");
		Employee emp3 = new Employee("Prahlad", "57543543654", "Phulera", "Cha");
		Employee emp4 = new Employee("Brijbhushan", "2431465321465", "Baliya", "pradhan");
		Employee emp5 = new Employee("Vikash", "35445345465", "Phulera", "sharma");
		Employee emp6 = new Employee("Sachiv", "36129887217", "phakauli", "Ji");

		System.out.println(emp1.equals(emp6));

		System.out.println(emp1.hashCode() + " " + emp6.hashCode());

		Set<Employee> set = new HashSet<Employee>();
		set.add(emp1);
		set.add(emp2);
		set.add(emp3);
		set.add(emp4);
		set.add(emp5);
		set.add(emp6);

		System.out.println(set.size());

	}

}

class Employee {
	String name;
	String accNo;
	String add;
	String lastName;

	public Employee(String name, String accNo, String add, String lastName) {
		super();
		this.name = name;
		this.accNo = accNo;
		this.add = add;
		this.lastName = lastName;
	}

//	@Override
//	public boolean equals(Object obj) {
//		Employee emp = (Employee) obj;
//		return emp.name.equals(this.name) & emp.accNo.equals(this.accNo) & emp.add.equals(this.add)
//				& emp.lastName.equals(this.lastName);
//	}

	@Override
	public int hashCode() {
		return this.name.hashCode() + this.accNo.hashCode() + this.add.hashCode() + this.lastName.hashCode();
	}
}
