package com.kodewala.streamapi4;

import java.util.Arrays;
import java.util.List;


public class Driver1 {

	public static void main(String[] args) 
	{
		// TASK -> Sort the given String by length
		
		List<String> cities = Arrays.asList("Pune", "Goa", "Ahmedabad", "Bengaluru", "Chennai", "Kolkata", "Pune");
		
		 cities.stream().distinct().sorted((a, b) -> a.length() - b.length()).
		forEach(c -> System.out.println(c));

	}

}
