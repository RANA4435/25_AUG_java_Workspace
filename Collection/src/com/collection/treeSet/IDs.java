package com.collection.treeSet;

import java.util.Set;
import java.util.TreeSet;

class Employes implements Comparable<Employes>{
	String name;
	int salary;
	String id;
	public Employes(String name, int salary, String id) {
		super();
		this.name = name;
		this.salary = salary;
		this.id = id;
	}
	@Override
	public int compareTo(Employes o) {
		System.out.println("Comparing the object :"+ this.id+" With the Existing ones : "+o.id);
		System.out.println("Result is : "+this.id.compareTo(o.id));
		return this.id.compareTo(o.id);
	}
	
}


public class IDs {
	public static void main(String[] args) {
		Employes emp = new Employes("Kamdev", 100000, "KD123");
		Employes emp1= new Employes("Kamdev", 100000, "RJ54256");
		Employes emp2 = new Employes("Kamdev", 100000, "kk223");
		
		Set<Employes> set = new TreeSet<Employes>();
		set.add(emp);
		set.add(emp1);
		set.add(emp2);
		
		for (Employes employes : set) {
			System.out.println(employes.id);
		}
	}

}
