package com.collection.hash3;

import java.util.HashSet;
import java.util.Set;

public class Driver {
	public static void main(String[] args) {
		
		Table tab = new Table("Kamdev", "Rana", "kamdevrana61@gmail.com");
		Table tab1 = new Table("Suraj", "Rana", "kamdevrana61@gmail.com");
		Table tab2= new Table("Satish", "Rana", "kamdevrana61@gmail.com");
		Table tab3 = new Table("Akash", "Rana", "kamdevrana61@gmail.com");
		Table tab4 = new Table("Ayush", "Rana", "kamdevrana61@gmail.com");
		Table tab5 = new Table("Daksh", "Rana", "kamdevrana61@gmail.com");
		Table tab6 = new Table("Dilip", "Rana", "kamdevrana61@gmail.com");
		Table tab7 = new Table("Sunil", "Rana", "kamdevrana61@gmail.com");
		Table tab8 = new Table("Badal", "Rana", "kamdevrana61@gmail.com");
		Table tab9 = new Table("sanjay", "Rana", "kamdevrana61@gmail.com");
		
		
		System.out.println(tab.hashCode()+" "+tab1.hashCode());
		
		
		
		Set<Table> set = new HashSet<Table>(64);
		set.add(tab1);
		set.add(tab2);
		set.add(tab3);
		set.add(tab4);
		set.add(tab5);
		set.add(tab6);
		set.add(tab7);
		set.add(tab8);
		set.add(tab9);
		System.out.println(set.size());
	}

}
class Table{
	String FirstName;
	String lastName;
	String email;
	public Table(String firstName, String lastName, String email) {
		super();
		FirstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}
	@Override
	public int hashCode() {
		return 23;
	}
	
}
