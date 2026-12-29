package com.streams;

import java.util.Optional;

public class NonRepeat {
	public static void main(String[] args) {
		String name = "Swiss";
		
		char arr[]= name.toCharArray();
		
		for(int index = 0;index<arr.length;index++) {
			if(name.indexOf(arr[index])==name.lastIndexOf(arr[index])) {
				System.out.println(arr[index]);
				break;
			}
		}
		Optional<Character> result= name.chars().mapToObj(c->(char)c).filter(c->name.indexOf(c)==name.lastIndexOf(c)).findFirst();
		
		System.out.println(result.get());
		
	}

}
