package com.collection.hash;

class Driver1 {

}

public class Driver {
	public static void main(String[] args) {

		String city = "Chennai";// it will have the same hascode() value
		String city1 = "Chennai";// it will have the same hascode() value
		// and the hascode() belongs to the Object class
		// Every Object will have the Hascode value
		
		System.out.println(city ==city1);

		int hash = city.hashCode();
		int has1 = city1.hashCode();

		System.out.println(hash);
		System.out.println(hash);

		String name = new String("Kamdev");// it will have the same hascode() value
		String name1 = new String("Kamdev");// it will have the same hascode() value

		int hash2 = name.hashCode();
		int hash3 = name1.hashCode();

		System.out.println(hash2);
		System.out.println(hash3);

		Driver1 d = new Driver1();

		Driver1 d1 = new Driver1();

		System.out.println(d.hashCode());

		System.out.println(d1.hashCode());

	}

}
