package com.collection.utility;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Driver2 {
	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Kamdev");
		list.add("Shravan");
		list.add("Akash");
		
		System.out.println(list);
		
		
		//if we want to create the fixed capacity arraylist then
		List<String> list1 = Arrays.asList("Rana","Yadav","Singh");// it becomes fixed array 
		//now you can not add or remove the Elements from the list you can jut replace it
		list.set(0, "Kamdev");
		System.out.println(list1);
		
		
		// now if we need to create the unmodified  list then
		List<String> unmodifiableCollection=  Collections.unmodifiableList(list);
		//it just give you the method to read only
		//list.set(0, null);
		System.out.println(unmodifiableCollection);
	}

}
