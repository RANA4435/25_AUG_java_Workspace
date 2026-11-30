package com.marker.shallow;

public class Driver {
	public static void main(String[] args) throws CloneNotSupportedException {
		Address address = new Address("Btm", "Bangalore", "Ranchi");
		
		Details details = new Details("Kamdev", "36129887217", 20, address);
		
		Details clonedObj = (Details) details.clone();
		 
		 details.address.line="Hazari";
		System.out.println("Addres of the cloned object:"+clonedObj.address.line);
		System.out.println("Deatails :"+details.address.line);
	}

}
