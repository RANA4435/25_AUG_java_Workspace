package com.collection.treeSet;

import java.util.Set;
import java.util.TreeSet;

class Employee implements Comparable<Employee>{

	@Override
	public int compareTo(Employee o ) {

		return 0;
	}
	
}

public class Treeset {
	public static void main(String[] args) {
		Set<Employee> ts = new TreeSet<Employee>();
		ts.add(new Employee( ));
		ts.add(new Employee());
		ts.add(new Employee());
		
		System.out.println(ts.size());
	}

}
