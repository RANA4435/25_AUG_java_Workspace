package com.marker;

public class Manage implements Cloneable {
	String name;
	String acc;
	int age;
	int salary;
	String add;
	String caste;
	public Manage(String name, String acc, int age, int salary, String add, String caste) {
		super();
		this.name = name;
		this.acc = acc;
		this.age = age;
		this.salary = salary;
		this.add = add;
		this.caste = caste;
	}
	public Object clone()throws CloneNotSupportedException{
		return super.clone();
	}
	

}
