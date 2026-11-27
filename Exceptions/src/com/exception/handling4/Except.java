package com.exception.handling4;

public class Except {
	public void doTake(int number) {
		validate(number);
		
	}
	private boolean validate(int number) {
		number=10;
		try {
			//risk code
			System.out.println("prfoem the divison if it is divided by the 0="+10/0);
		}
		catch(ArithmeticException e) {
			System.out.println("Any number can not divisible by 0");
			e.printStackTrace();
		}
		finally {
			System.out.println("Allowed to print if there is a exception or not");
		}
		return true;
	}

}
