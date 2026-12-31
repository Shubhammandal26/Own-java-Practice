package com.kodewala.streamapi7;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Driver3 {

	public static void main(String[] args) 
	{
		// Task -> Find the name start with "M" in list and remaining in another list 

		List<String> cities = Arrays.asList("Mumbai", "Delhi", "Bengaluru", "Hyderabad", "Chennai", "Kolkata", "Pune",
				"Ahmedabad", "Jaipur", "Lucknow", "Bhopal", "Indore", "Patna", "Ranchi", "Jamshedpur", "Bhubaneswar",
				"Cuttack", "Guwahati", "Chandigarh", "Amritsar", "Ludhiana", "Varanasi", "Prayagraj", "Kanpur", "Agra",
				"Meerut", "Noida", "Gurugram", "Faridabad", "Dehradun", "Haridwar", "Shimla", "Srinagar", "Jammu",
				"Udaipur", "Jodhpur", "Kota", "Surat", "Vadodara", "Rajkot", "Nashik", "Nagpur", "Aurangabad", "Thane",
				"Mysuru", "Mangaluru", "Kochi", "Thiruvananthapuram", "Coimbatore", "Madurai");
		
		Map<Boolean, List<String>> city = cities.stream().collect(Collectors.partitioningBy(b -> b.startsWith("M")));
		System.out.println(city);

	}

}
