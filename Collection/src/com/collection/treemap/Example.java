
package com.collection.treemap;

import java.util.Map;
import java.util.TreeMap;

class Employee implements Comparable<Employee> {

    String name;
    String id;

    public Employee(String name, String id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public int compareTo(Employee o) {
        int result = this.name.compareTo(o.name);

        if (result == 0) {
            return this.id.compareTo(o.id);
        }

        return result;
    }
}

public class Example {

    public static void main(String[] args) {

        Employee emp = new Employee("Kamdev", "KD123");
        Employee emp1 = new Employee("Ram", "RD7653");
        Employee emp2 = new Employee("Shyam", "SD6563");

        TreeMap<Employee, String> map = new TreeMap<>();

        map.put(emp, "Java Developer");
        map.put(emp1, "Python Developer");
        map.put(emp2, "Backend Developer");

        for (Map.Entry<Employee, String> entry : map.entrySet()) {

            System.out.println(
                entry.getKey().name + " = " + entry.getValue()
            );
        }
    }
}
