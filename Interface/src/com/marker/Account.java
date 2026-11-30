package com.marker;

public class Account implements Cloneable {
	String name;
	String add;
	int age;
	public Account(String name, String add, int age) {
		super();
		this.name = name;
		this.add = add;
		this.age = age;
	}
	public Object clone()throws CloneNotSupportedException{
		return super.clone();
	}

}
