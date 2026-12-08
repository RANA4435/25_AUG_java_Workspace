package com.collection.treeSet;

import java.util.Set;
import java.util.TreeSet;

class Students implements Comparable<Students>{
	String name;

	public Students(String name) {
		super();
		this.name = name;
	}

	@Override
	public int compareTo(Students o) {
		// TODO Auto-generated method stub
		return this.name.compareTo(o.name);
	}
	
}

public class Driver4 {
	public static void main(String[] args) {
		Students sts = new Students("Kamdev");
		Students sts1 = new Students("Kamdev");
		Students sts2 = new Students("Salman");
		
		
		Set<Students> set = new TreeSet<Students>();
		set.add(sts);
		set.add(sts1);
		set.add(sts2);
		
		for (Students students : set) {
			System.out.println(students.name);
		}
	}

}
