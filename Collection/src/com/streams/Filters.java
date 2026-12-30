package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Filters {
	public static void main(String[] args) {
		List<String> city = Arrays.asList("Bengaluru", "Mumbai", "Delhi", "Chennai", "Hyderabad", "Kolkata", "Pune",
				"Ahmedabad", "Jaipur", "Lucknow", "Surat", "Kanpur", "Nagpur", "Indore", "Bhopal", "Patna", "Ranchi",
				"Raipur", "Bhubaneswar", "Guwahati", "Chandigarh", "Amritsar", "Ludhiana", "Agra", "Varanasi",
				"Prayagraj", "Meerut", "Noida", "Gurugram", "Faridabad", "Kochi", "Thiruvananthapuram", "Coimbatore",
				"Madurai", "Mysuru", "Mangaluru", "Vijayawada", "Visakhapatnam", "Guntur", "Tirupati", "Nashik",
				"Aurangabad", "Kolhapur", "Jodhpur", "Udaipur", "Dehradun", "Shimla", "Srinagar", "Jammu", "Panaji");
		
	   Map<Boolean, List<String>>	result= city.stream().collect(Collectors.partitioningBy(w->w.startsWith("M")));
	   System.out.println(result);
	}

}
