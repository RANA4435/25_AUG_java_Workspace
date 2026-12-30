package com.streams;

import java.util.Arrays;
import java.util.List;

public class Parallel1 {

	public static void main(String[] args) {

		List<String> city = Arrays.asList("Bengaluru", "Mumbai", "Delhi", "Chennai", "Hyderabad", "Pune", "Kolkata",
				"Jaipur", "Mysuru", "Kochi", "Ahmedabad", "Surat", "Lucknow", "Kanpur", "Nagpur", "Indore", "Bhopal",
				"Patna", "Ranchi", "Raipur", "Bhubaneswar", "Guwahati", "Chandigarh", "Amritsar", "Ludhiana", "Agra",
				"Varanasi", "Prayagraj", "Meerut", "Noida", "Gurugram", "Faridabad", "Dehradun", "Shimla", "Srinagar",
				"Jammu", "Panaji", "Nashik", "Kolhapur", "Aurangabad", "Jodhpur", "Udaipur", "Kota", "Ajmer", "Alwar",
				"Coimbatore", "Madurai", "Salem", "Tiruchirappalli", "Tirunelveli", "Mangaluru", "Hubballi", "Belagavi",
				"Dharwad", "Davangere", "Vijayawada", "Visakhapatnam", "Guntur", "Tirupati", "Nellore", "Warangal",
				"Karimnagar", "Nizamabad", "Khammam", "Kurnool", "Thrissur", "Kozhikode", "Kannur", "Palakkad",
				"Alappuzha", "Kollam", "Kottayam", "Thiruvananthapuram", "Erode", "Vellore", "Cuttack", "Puri",
				"Sambalpur", "Rourkela", "Balasore", "Durgapur", "Asansol", "Siliguri", "Howrah", "Kharagpur",
				"Gwalior", "Jabalpur", "Rewa", "Satna", "Sagar", "Bilaspur", "Korba", "Dhamtari", "Jagdalpur",
				"Ambikapur", "Gaya", "Muzaffarpur", "Bhagalpur", "Darbhanga", "Purnia");

		city.parallelStream().map(c -> c.toUpperCase())
				.forEach(w -> System.out.println(w + " Execution " + Thread.currentThread().getName()));
	}
}