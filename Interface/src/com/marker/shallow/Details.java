package com.marker.shallow;

public class Details implements Cloneable {
	String name;
	String accNo;
	int age;
	Address address;
	public Details(String name, String accNo, int age, Address address) {
		super();
		this.name = name;
		this.accNo = accNo;
		this.age = age;
		this.address = address;
	}
	
	public Object clone()throws CloneNotSupportedException{
		Details d = (Details) super.clone();
		d.address=(Address) address.clone();
		return d; 
	}

}
