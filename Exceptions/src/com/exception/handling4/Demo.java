package com.exception.handling4;

class Main{
	void display(Number n ) {
		System.out.println("Number");
	}
	void display(Integer n ) {
		System.out.println("Integer");
	}
}

public class Demo {
	
	public static void main(String[] args) {
	Main main = new Main();
	main.display(null);
		
	}

}
