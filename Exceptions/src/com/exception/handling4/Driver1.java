package com.exception.handling4;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class Driver1 {
	public static void main(String[] args) {
		String fileName = "txt.xml";
		try (FileOutputStream fis = new FileOutputStream(new File(fileName));) {
			System.out.println("Getting the connection ");
			String name = "kamdev";
			name.charAt(0);

			System.out.println("closing the connection");

		} catch (FileNotFoundException e) {

			e.printStackTrace();
		} catch (IOException e) {

			e.printStackTrace();
		}
	}
}
