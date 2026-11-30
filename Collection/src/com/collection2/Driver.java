package com.collection2;

import java.util.ArrayList;

public class Driver {
	public static void main(String[] args) {
		// Creating the Container that can store the String Object
		ArrayList<String> cities = new ArrayList<String>();

		cities.add("Ranchi");
		cities.add("Bangalore");
		cities.add("Delhi");
		cities.add("Mumbai");
		cities.add("Indore");
		cities.add("Bhopal");
		cities.add("Bengal");
		cities.add("Andhra");

		cities.ensureCapacity(100);// to increase the the size of (Capacity)
		cities.trimToSize();// to match the capacity we use trimTosize() like we have box of 100 elements
							// and few are filled and the rest are blank in that case we use trimToSize

		// cities.remove(3);//O(n)
		// cities.add(2, "Barhi");//O(n)
		// cities.add(8, "Barhi");//O(1)
		// cities.clear();
		cities.set(0, "Hazaribagh");// are similar to add(index,"elements") but the main differ is that add() method
		// method will add the elements without roving it but set() method will remove
		// the existing one and set the new value at the place

		System.out.println("The Cities Will :" + cities);
	}

}
