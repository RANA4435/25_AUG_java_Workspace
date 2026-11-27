
package com.fn1;

interface ICalPrice {
	void cals(int a, int b);
}

public class Driver {

	public static void main(String[] args) {

		ICalPrice cal = (a, b) -> {
			int result = (b / a) * 9;

			System.out.println("Perform the task = " + result);
		};

		cal.cals(7, 69);
	}
}
