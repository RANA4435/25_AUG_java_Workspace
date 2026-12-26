package com.streams;

import java.util.Arrays;
import java.util.List;

public class ShortMarks {
	public static void main(String[] args) {
		List<Integer> marks = Arrays.asList(45, 90, 65, 80, 55, 95);
		
		marks.stream().distinct().sorted((a,b)->Integer.compare(b, a)).forEach(k->System.out.println(k));
	}

}
