
package com.collection.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

class Students {

    String name;
    int id;

    public Students(String name, int id) {
        this.name = name;
        this.id = id;
    }
}

public class Driver1 {

    public static void main(String[] args) {

        Students Std = new Students("Rubain", 23);
        Students Std1 = new Students("Rubain1", 23);
        Students Std2 = new Students("Rubain2", 23);
        Students Std3 = new Students("Rubain3", 23);

        Map<Students, Integer> map = new HashMap<>();

        map.put(Std, 100);
        map.put(Std1, 200);
        map.put(Std2, 300);
        map.put(Std3, 400);

        System.out.println("Map Size: " + map.size());
        for(Entry<Students, Integer> entry:map.entrySet()) {
        	System.out.println("Key :"+map.containsValue(23));
        }
    }
}
