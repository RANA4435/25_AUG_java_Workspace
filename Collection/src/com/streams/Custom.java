package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

class Customer {
	int age;
	String name;

	public Customer(int age, String name) {
		super();
		this.age = age;
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Name:" + name;
	}
}

public class Custom {
	public static void main(String[] args) {

		Customer c = new Customer(24, "Rana");
		Customer c1 = new Customer(23, "Yadav");
		Customer c2 = new Customer(22, "Singh");

		List<Customer> list = Arrays.asList(c, c1, c2);

//		list.stream().flatMap(customer -> customer.getName().chars().mapToObj(ch -> (char) ch))
//				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
//				.filter(entry -> entry.getValue() == 1).findFirst().ifPresent(System.out::println);

		Map<Character, List<Character>> result = list.stream()
			    .flatMap(customer -> customer.getName().chars()
			        .mapToObj(custome -> (char) custome))
			    .collect(Collectors.groupingBy(k -> k));

			System.out.println(result);	System.out.println(result);
	}

}
