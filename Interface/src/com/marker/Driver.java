package com.marker;

public class Driver {
	public static void main(String[] args) throws CloneNotSupportedException {
		Account acc = new Account("Kamdev", "BTM Bangalore", 20);
		
		 Account clonedObj =(Account) acc.clone();
		 System.out.println("Cloning the address:"+clonedObj.add);
		 
		 if(acc instanceof Cloneable) {
			 System.out.println("True");
		 }else {
			 System.out.println("Return False");
		 }
	}

}
