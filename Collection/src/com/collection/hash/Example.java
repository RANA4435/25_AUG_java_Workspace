package com.collection.hash;

import java.util.HashSet;
import java.util.Set;

public class Example {
	public static void main(String[] args) {
		// The Default capacity is 16

		// The load factor is =75%-->.75
		// so the Threshold is 12
		Set<String> set = new HashSet<String>();
		set.add("BLR1");
		set.add("BLR2");
		set.add("BLR3");
		set.add("BLR4");
		set.add("BLR5");
		set.add("BLR6");
		set.add("BLR7");
		set.add("BLR8");
		set.add("BLR9");
		set.add("BLR10");
		set.add("BLR11");
		set.add("BLR12");
		// FOR now the Threshold value is 12-->till the 12th elements, because
		// -->16*.75=12 ;

		set.add("BLR13");// After adding the 13th elements the capacity will become doubled-->32

		System.out.println(set);
	}

}
