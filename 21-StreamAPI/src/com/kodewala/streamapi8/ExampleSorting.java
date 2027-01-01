package com.kodewala.streamapi8;

import java.util.Arrays;
import java.util.List;



public class ExampleSorting {

	public static void main(String[] args) 
	{
		// Task -> Sort given string by length
		
		List<String> cities = Arrays.asList("Patna", "Delhi", "Chennai", "Kochi", "Goa", "Mumbai", "Pune", "Jaipur",
				"Lucknow", "Bengaluru", "Hyderabad", "Chandigarh", "Visakhapatnam");
		
		cities.stream().sorted((a, b) -> a.length() - b.length()).forEach(c -> System.out.println(c));
		
		

	}

}
