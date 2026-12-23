package com.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FlatMap {

    public static void main(String[] args) {

        List<String> list = new ArrayList<String>();

        list.add("Kamdev");
        list.add("Satish");
        list.add("Suraj");
        list.add("Santosh");
        list.add("Sunil");

        Stream<String> stream = list.stream();

        Stream<String> transform = stream.flatMap(
            c -> c.chars()
                  .mapToObj(ch -> String.valueOf((char) ch))
        );

        List<String> result = transform.collect(Collectors.toList());

        System.out.println(result);
    }
}