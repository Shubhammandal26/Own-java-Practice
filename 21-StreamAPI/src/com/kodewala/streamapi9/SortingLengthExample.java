package com.kodewala.streamapi9;

import java.util.Arrays;
import java.util.List;

import java.util.stream.Collectors;


public class SortingLengthExample {

	public static void main(String[] args) 
	{
		// Sort Strings based on their length.
		
		List<String> cities = Arrays.asList("Punjab", "Pune", "Goa", "Hyderabad", "Lucknow", "Bengalore", "Chennai", "Ahmedabad", "Kochi",
				"Bhubaneswar", "Ranchi", "Kolkata", "Chandigarh", "Jaipur", "Raipur", "Thiruvananthapuram", "Visakhapatnam");
		
		List<String> city = cities.stream().sorted((a, b) -> a.length() - b.length()).collect(Collectors.toList());
		System.out.println(city);
	}

}
