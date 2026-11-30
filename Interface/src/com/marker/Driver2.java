package com.marker;

public class Driver2 {
	public static void main(String[] args) throws CloneNotSupportedException {
//		String name;
//		String acc;
//		int age;
//		int salary;
//		String add;
//		String caste;
		Manage man = new Manage("Kamdev","36129887217" , 20, 10000000, "Barhi", "Hindu");
		
		Manage clonedObj = (Manage) man.clone();
		System.out.println("Printed the cloned object:"+clonedObj.acc);
		
		if(man instanceof Cloneable) {
			System.out.println("Allowed  to clone the Object");
		}else {
			System.out.println("Not Allowed to clone");
		}
		
		}

}
