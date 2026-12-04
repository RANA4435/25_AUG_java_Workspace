package com.collection.hash2;

import java.util.HashSet;
import java.util.Set;

public class Driver {
	public static void main(String[] args) {
		Customer c1 = new Customer("Satish", "Yadav", "sy@gmail");
		Customer c2 = new Customer("Sunil", "Yadav", "sy@gmail");
		Customer c3 = new Customer("Suraj", "Kumar", "sy@gmail");
		Customer c4 = new Customer("Dilip", "Singh", "sy@gmail");
		Customer c5 = new Customer("Satish", "Yadav", "sy@gmail");
		
		System.out.println(c1.equals(c5));
		
		System.out.println(c1.hashCode()+ " " +  c5.hashCode());
		
		
		Set<Customer> set = new HashSet<Customer>();
		set.add(c1);
		set.add(c2);
		set.add(c3);
		set.add(c4);
		set.add(c5);
		
		System.out.println(set.size());
		
	}

}
class Customer{
	String firstName;
	String lastName;
	String gmail;
	public Customer(String firstName, String lastName, String gmail) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.gmail = gmail;
	}
	
//	@Override
//	public boolean equals(Object obj) {
//		Customer c = (Customer) obj;
//		return c.firstName.equals(this.firstName) & c.lastName.equals(this.lastName) & c.gmail.equals(this.gmail);
//	}
	@Override
	public int hashCode() {
		return this.firstName.hashCode() + this.lastName.hashCode() + this.gmail.hashCode() ;
	}
}
