package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

class Emplo{
	int id;

	public Emplo(int id) {
		super();
		this.id = id;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	@Override
	public String toString(){
		return "ID:"+id;
	}
}

public class Empl {
	public static void main(String[] args) {
		//List<Integer> list= Arrays.asList(101,102);
		
		IntStream.rangeClosed(101, 110)
        .forEach(id -> System.out.println("Employee ID: " + id));
	}

}
