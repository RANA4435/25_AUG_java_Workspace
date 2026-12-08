package com.collection.treeSet;

import java.util.Set;
import java.util.TreeSet;

class Student implements Comparable<Student>{
	int rollNo;
	String name;
	int marks;
	public Student(int rollNo, String name, int marks) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.marks = marks;
	}
	@Override
	public int compareTo(Student o) {
		// TODO Auto-generated method stub
		return Integer.compare(o.marks, this.marks);
	}
	
}

public class Driver3 {
	public static void main(String[] args) {
		Student std = new Student(1, "kamdev", 200);
		Student std1 = new Student(2, "Rohan", 100);
		Student std2 = new Student(3, "Kumud", 150);
		
		Set<Student> set = new TreeSet<Student>();
		set.add(std);
		set.add(std1);
		set.add(std2);
		
		for (Student student : set) {
			System.out.println(student.marks);
		}
			
		}
	}

//  .2340  , .345. .12 , .900  9 12 234 345


