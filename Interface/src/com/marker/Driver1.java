package com.marker;

public class Driver1 {
	public static void main(String[] args) throws CloneNotSupportedException {
		Details details = new Details("Kamdev", "36129887217", 20, 1000000);

		Details clonedObj = (Details) details.clone();
		System.out.println("Print the cloned Object:" + clonedObj.age);

		if (details instanceof Cloneable) {
			System.out.println("If the Object belongs to the cloning then allowed to print the cloned object");
		} else {
		}
		System.out.println("dont allowed to print the object");
	}

}
