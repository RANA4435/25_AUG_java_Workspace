package com.marker;

public class Details implements Cloneable {
	String name;
	String accNo;
	int age;
	int salary;
	public Details(String name, String accNo, int age, int salary) {
		super();
		this.name = name;
		this.accNo = accNo;
		this.age = age;
		this.salary = salary;
	}
	
	public Object clone()throws CloneNotSupportedException{
		return super.clone();
	}

}
