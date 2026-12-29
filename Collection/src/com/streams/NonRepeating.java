package com.streams;

public class NonRepeating {
	public static void main(String[] args) {
		String str = "swiss";

		char arr[] = str.toCharArray();

		for (int index = 0; index < arr.length; index++) {

			if (str.indexOf(arr[index]) == str.lastIndexOf(arr[index])) {
				System.out.println("First non-repeating character: " + arr[index]);
				System.out.println(arr[index]);
				break;
			}
		}
		Character output = str.chars().mapToObj(c -> (char) c).filter(c -> str.indexOf(c) == str.lastIndexOf(c))
				.findFirst().get();
		System.out.println(output);
	}

}
