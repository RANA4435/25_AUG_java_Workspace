package com.streams;

import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver {

    public static void main(String[] args) {

        // Storage
        List<String> list = new ArrayList<>();

        list.add(" BLR");
        list.add(" Ch");
        list.add(" Mumbai");
        list.add(" Ranchi");
        list.add(" Bhub");

        // Processing
        for (String city : list) {

            if (city.trim().startsWith("M")) {
                System.out.println(city);
            }
        }
        //Another process to find the city is stream
        
       List<String> result= list.stream().filter(city->city.startsWith("B")).collect(Collectors.toList());
       System.out.println(result);
    }
}