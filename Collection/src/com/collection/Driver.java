package com.collection;

public class Driver {
	public static void main(String[] args) {
		// what is the use of the collection in java is --> is to store the data process
		// the data and again store the data
		// store the data of price -->container(Box) which will holds  some integer  value of the
		// price

		int price[] = { 35431, 6586562, 554, 665, 23456, 54721, 552, 6547 };//memory -->heap-->store to DB
		// process the data
		for (int index = 0; index < price.length; index++) {
			int currentPrice = price[index];
			//System.out.println("Current price="+currentPrice);
			if (currentPrice > 1000) {
				System.out.println("Print the value above the 1000 =" + currentPrice);
			}
		}

	}

}
