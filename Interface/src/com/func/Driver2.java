package com.func;

public class Driver2 {
	public static void main(String[] args) {
		IAccount acc = (name,age,salary)->{
			System.out.println("Open the Account:"+name);
			return "Opening account is odne";
		};
		acc.account("Kamdev", 20, 200000);
		//System.out.println("The result is:"+result);
	}

}
