package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Partitioning {
		public static void main(String[] args) {
			  List<String> city = Arrays.asList(
			            "Bengaluru", "Mumbai", "Delhi", "Chennai", "Hyderabad", "Pune", "Kolkata",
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
			            "Ambikapur", "Gaya", "Muzaffarpur", "Bhagalpur", "Darbhanga", "Purnia"
			        );
			  
			 Map<Boolean, List<String>> result= city.stream().collect(Collectors.partitioningBy(w->w.startsWith("M")));
			 System.out.println(result);
			 
			 
			 
			Map<Boolean, List<String>> results= city.stream().collect(Collectors.partitioningBy(w->w.length()>6));
			System.out.println(results);
		}

}
