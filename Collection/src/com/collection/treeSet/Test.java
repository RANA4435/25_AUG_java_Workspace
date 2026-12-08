package com.collection.treeSet;

import java.util.Set;
import java.util.TreeSet;

class Table implements Comparable<Table>{
	String name;
	String address;
	String id;
	public Table(String name, String address, String id) {
		super();
		this.name = name;
		this.address = address;
		this.id = id;
	}
	@Override
	public int compareTo(Table o) {
		
		return this.name.compareTo(o.name) + this.address.compareTo(o.address) + this.id.compareTo(o.id);
	}
	
}

public class Test {
	public static void main(String[] args) {
		Table tab = new Table("Kamdev", "Barhi", "KD123");
		Table tab1 = new Table("Rohit", "Hazaribagh", "RDJ123");
		Table tab2 = new Table("Suraj", "Ranchi", "SDJ!@");
		Table tab3 = new Table("Satish", "Simdega", "SKY23");
		
		Set<Table> set = new TreeSet<Table>();
		set.add(tab);
		set.add(tab1);
		set.add(tab2);
		set.add(tab3);
		
		for (Table table : set) {
			System.out.println(table.name+" "+table.address+" "+table.id);
		}
		System.out.println(set.size());
	}

}
