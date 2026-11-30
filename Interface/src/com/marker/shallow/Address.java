package com.marker.shallow;

public class Address implements Cloneable {
	String line;
	String line2;
	String line3;
	public Address(String line, String line2, String line3) {
		super();
		this.line = line;
		this.line2 = line2;
		this.line3 = line3;
	}
	
	public Object clone()throws CloneNotSupportedException{
		return super.clone();
	}

}
