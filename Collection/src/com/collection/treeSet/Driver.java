package com.collection.treeSet;

import java.util.Set;
import java.util.TreeSet;

public class Driver {
	public static void main(String[] args) {
		// it does not allow the null and it is used to sort the elements by ASCII   value
		// and it does not allow the duplicacy;
		//it does not allow the null values;
		Set<String> set = new TreeSet<String>();// O(log N)
		set.add("Ranchi");
		set.add("Patna");
		set.add("Delhi");
		set.add("Jaipur");
		set.add("Gujarat");
		set.add("Chandigarh");
		set.add("Bhopal");
		set.add("Pune");
		
		System.out.println(set);
		

	}

}
