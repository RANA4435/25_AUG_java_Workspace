package com.exception.handling4;

public class StackOver {
	public void method1() {
		System.out.println("Calling method ");
		method2();
		System.out.println("End of the method 1");
	}
	public void method2() {
		System.out.println("Executing method2");
		method1();
		System.out.println("End of method2");
	}

}
