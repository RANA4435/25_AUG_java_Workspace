
package com.func;

public class Driver {

	public static void main(String[] args) {
		
		

		ICalculate cal = (a, b) -> {
			System.out.println("Calculate the two numbers: " + (a * b));
		};

		cal.doCalculate(10, 20);
	}
}
