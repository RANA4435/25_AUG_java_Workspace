package com.func;

public class Driver3 {
	public static void main(String[] args) {
		ITable add =(a)->{
			for(int i=1;i<=10;i++) {
				System.out.println(a*i);
			}
			
		};
		add.multiple(2);
	}

}
