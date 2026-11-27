package com.exception.handling4;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayInput {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		ArrayList<String> list = new ArrayList<String>();
		
		list.add("Kamdev");
		//taking the 7 name from the vm Arguments
		for(int i=1;i<7;i++) {
			System.out.println("Pleasee Enter the name :");
			String name=scan.nextLine();
			
			list.add(name);
		}
		System.out.println(list);
	}

}
