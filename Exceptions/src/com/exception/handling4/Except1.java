package com.exception.handling4;

public class Except1 {
	public static void main(String[] args) {
		System.out.println("Started the main");
		Except1 except = new Except1();
		except.doTake();
		System.out.println("ENDED the main");
		
	}
	public void doTake() {
		System.out.println("Started the doTake");
		validate();
		System.out.println("Ended the dotake");
		
	}
	private boolean validate() {
		try {
			int amount=10/0;
			System.out.println("print the value="+amount);
		}catch(Exception e) {
			System.out.println("The numbers can not be divided by the 0=");
			e.printStackTrace();
		}
		return true;
	}

}
