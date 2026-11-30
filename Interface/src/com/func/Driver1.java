package com.func;

public class Driver1 {
	public static void main(String[] args) {
		 IAdd add = (a,b)->{
			 System.out.println("Add the Numbers and see the ouptut:"+(a+b));
		 };
		 add.doAdd(10, 200);
	}

}
