package com.exception.handling4;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class Class {
	public static void main(String[] args) {
		String fileName="txt.xml";
		FileOutputStream fis=null;
		try {
			 fis = new FileOutputStream(new File(fileName));
			 String name=null;
			 name.charAt(0);
			 
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
		}
		finally {
			System.out.println("Making connection");
			try {
				fis.close();
			} catch (IOException e) {
				
				e.printStackTrace();
			}
			System.out.println("Connection is closed");
			
		}
	}

}
