package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingLength {
	public static void main(String[] args) {
        List<String> list = Arrays.asList("Ramgarh","Hazaribagh","Ranchi","Chatra","Giridih");
        
       Map<Object, List<String>> result= list.stream().collect(Collectors.groupingBy(k->k.length()));
       System.out.println(result);
	}

}
