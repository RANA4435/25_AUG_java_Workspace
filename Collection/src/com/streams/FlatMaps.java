package com.streams;

import java.util.Arrays;
import java.util.List;

public class FlatMaps {

	public static void main(String[] args) {

		List<List<Integer>> list = Arrays.asList(Arrays.asList(168, 25636, 653, 987), Arrays.asList(5432, 756, 763),
				Arrays.asList(543, 6753, 67565, 344));

		System.out.println(list);

		list.stream().flatMap(sho -> sho.stream()).forEach(k -> System.out.println(k));
	}
}