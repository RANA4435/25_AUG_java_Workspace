package com.collection.treeSet;

import java.util.Set;
import java.util.TreeSet;

class Tables implements Comparable<Tables> {
	int age;

	public Tables(int age) {
		super();
		this.age = age;
	}

	@Override
	public int compareTo(Tables o) {
		// TODO Auto-generated method stub
		return Integer.compare(o.age, this.age);
	}

}

public class Driver6 {
	public static void main(String[] args) {

		Tables tab = new Tables(10);

		Tables tab1 = new Tables(30);

		Tables tab2 = new Tables(20);
		Tables tab3 = new Tables(50);
		
		Set<Tables> set = new TreeSet<Tables>();
		set.add(tab);
		set.add(tab1);
		set.add(tab2);
		set.add(tab3);
		
		for (Tables tables : set) {
			System.out.println(tables.age);
		}


	}

}
