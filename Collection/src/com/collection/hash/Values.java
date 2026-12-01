package com.collection.hash;
class Person{
	String kamu = "Ram";
	String ramu = "Ram";
}

public class Values {
	public static void main(String[] args) {
		
		Values val = new Values();
		Values val1 = new Values();
		
		int hash5 = val.hashCode();
		int hash6 = val1.hashCode();
		
		System.out.println(hash5);
		System.out.println(hash6);

		String name = "Kamdev";
		String name1 = "Kamdev";

		int hash4 = name1.hashCode();

		int hash = name.hashCode();
		System.out.println(hash4);
		System.out.println(hash);

		int a = 10;
		int hash1 = Integer.hashCode(a);

		System.out.println(hash1);

		String kam = new String("Salman");
		String ram = new String("Salman");

		int hash2 = kam.hashCode();
		int hash3 = ram.hashCode();

		System.out.println(hash2);
		System.out.println(hash3);
		
		Person kl = new Person();
		Person kl1 = new Person();
		
		int hash7 = kl.hashCode();
		int hash8 = kl1.hashCode();
		
		System.out.println(hash7);
		System.out.println(hash8);

	}

}
