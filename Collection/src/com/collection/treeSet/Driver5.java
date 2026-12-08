package com.collection.treeSet;

import java.util.Set;
import java.util.TreeSet;

class Lamp implements Comparable<Lamp> {
	String name;
	String colour;
	int price;

	public Lamp(String name, String colour, int price) {
		super();
		this.name = name;
		this.colour = colour;
		this.price = price;
	}

	@Override
	public int compareTo(Lamp o) {
		// TODO Auto-generated method stub
		return Integer.compare(o.price, this.price);
	}

}

public class Driver5 {
	public static void main(String[] args) {

		Lamp lamp1 = new Lamp("Mahindra", "Red", 1000);
		Lamp lamp2 = new Lamp("Sonalika", "Blue", 2000);
		Lamp lamp3 = new Lamp("TrackStar", "Black", 4000);

		Set<Lamp> lamp = new TreeSet<Lamp>();

		lamp.add(lamp1);
		lamp.add(lamp2);
		lamp.add(lamp3);

		for (Lamp lamp4 : lamp) {
			System.out.println(lamp4.price);
			
	
		}
		System.out.println("lamp1".compareTo("lamp2"));

	}

}
