package com.collection.hash1;

public class Driver2 {
	public static void main(String[] args) {
		Table emp1 = new Table("Kamdev");
		Employeess emp2 = new Employeess("Kamdev");
		
		System.out.println(emp1.equals(emp2));
		
	}

}
class Table{
	String name;

	public Table(String name) {
		super();
		this.name = name;
	}
	
}
class Employeess{
	String name;

	public Employeess(String name) {
		super();
		this.name = name;
	}
	
}
