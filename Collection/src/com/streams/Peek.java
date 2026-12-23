package com.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Peek {

    public static void main(String[] args) {

        List<String> list = new ArrayList<String>();

        list.add("Kamdev");
        list.add("Satish");
        list.add("Suraj");
        list.add("Sunil");
        list.add("Ajay");

        Stream<String> stream = list.stream();

        Stream<String> transform = stream.peek(e ->
            System.out.println("Checking: " + e.contains("Kamdev"))
        );

        List<String> result = transform.collect(Collectors.toList());

        System.out.println("Final List: " + result);
    }
}