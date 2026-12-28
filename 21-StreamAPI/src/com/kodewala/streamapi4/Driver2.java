package com.kodewala.streamapi4;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Driver2 {

	public static void main(String[] args) 
	{
		
		List<String> cities = Arrays.asList("Pune", "Goa", "Ahmedabad", "Bengaluru", "Chennai", "Kolkata", "Hyderabad");
		
		// TASK -> Find the longest City name from the given city name
		cities.stream().max(Comparator.comparingInt(String::length)).ifPresent(c -> System.out.println(c));
		
		// TASK -> Find the shortest City name from the given city name
		
		cities.stream().min(Comparator.comparingInt(String::length)).ifPresent(s -> System.out.println(s));

	}

}
