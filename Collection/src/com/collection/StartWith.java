package com.collection;

import java.util.ArrayList;
import java.util.Scanner;

public class StartWith {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		ArrayList<String> kk = new ArrayList<String>();
//		kk.add("Rana");
//		kk.add("Ramu");
//		kk.add("Ashish");
//		kk.add("Ankit");
//		kk.add("Rana");
//		kk.add("salman");
//		kk.add("Kamdev");
		
		for(int i = 1; i<6; i++) {
			System.out.println("enter number : ");
			String name = sc.nextLine();
			
			kk.add(name);
		}
		
//		System.out.println("Finding the first Occurence of Rana ="+kk.indexOf("Rana"));
//		kk.removeIf(name->!name.startsWith("A"));
//		System.out.println("filters name that starts with A="+kk);
		System.out.println(kk);
		
	}
}
