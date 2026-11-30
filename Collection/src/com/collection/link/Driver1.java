package com.collection.link;

import java.util.LinkedList;

public class Driver1 {
	public static void main(String[] args) {
		LinkedList<Integer> list = new LinkedList<Integer>();
		String name="40";
		list.add(10);
		list.add(20);
		list.add(30);
		
		Integer num = Integer.valueOf(name);
		System.out.println(num);
		//list.remove(1);//removing the values of index 1
		//System.out.println(Integer.valueOf(10));//this will convert  the particular value if exist then
		System.out.println(list);
	}

}
