package com.kodewala.streamapi8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ExampleGrouping {

	public static void main(String[] args) 
	{
		// Task -> Grouping By words
		
		List<String> cities = Arrays.asList("Punjab", "Pune", "Goa", "Hyderabad", "Lucknow", "Bengalore", "Chennai", "Ahmedabad", "Kochi",
				"Bhubaneswar", "Ranchi", "Kolkata", "Chandigarh", "Jaipur", "Raipur", "Thiruvananthapuram", "Visakhapatnam");
		
		 Map<Object, List<String>> city = cities.stream().collect(Collectors.groupingBy(w -> w.length()));
		 System.out.println(city);

	}

}
