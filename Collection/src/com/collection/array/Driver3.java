package com.collection.array;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Driver3 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Kamdev","Ram","Shyam");
		Iterator<String> itr = list.iterator();
		while (itr.hasNext()) {
			String string = (String) itr.next();
			list.remove(0);//Now it is going to throw an UnsupportedException
			//because it fixed in size we can not add or remove the elements 
			//we  can just set the value
			//so we can say that it is modifiable 
			System.out.println(string);
		}
	}

}
