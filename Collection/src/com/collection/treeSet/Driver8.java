package com.collection.treeSet;

import java.util.Set;
import java.util.TreeSet;

class Name implements Comparable<Name>{
	String name;
	int age;
	public Name(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	@Override
	public int compareTo(Name o) {
		// TODO Auto-generated method stub
		return this.name.compareTo(o.name)+Integer.compare(this.age, o.age);
	}
	
}

public class Driver8 {
	public static void main(String[] args) {
		Name name  = new Name("Kamdev", 20);
		Name name1 = new Name("Ram", 20);
		Name name2 = new Name("Shyam", 20);
		Name name3 = new Name("Salman", 20);
		
		Set<Name> set = new TreeSet<Name>();
		set.add(name);
		set.add(name1);
		set.add(name2);
		set.add(name3);
		
		for (Name name4 : set) {
			System.out.println(name4.name+" "+name4.age);
		}
	}

}
