package com.interface13;
class Statics{
	static void doDisplay() {
		System.out.println("Welcome to the Jungle");
		System.out.println("We hope that you had a great journey");
	}
}

public class Driver1 {
	public static void main(String[] args) {
		Driver1 dr = new Driver1();
		Statics.doDisplay();
		
	}
	

}
