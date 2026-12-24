package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class Driver1 {

	public static void main(String[] args) 
	{
		List<String> cities = Arrays.asList("Bengaluru", "Pune", "Ahmedabad", "Chennai", "Mumbai", "Kolkata", "Bhubaneswar",
				"Visakhapatnam", "Thiruvananthapuram");
		
//		sort the cities by length
		cities.stream().sorted((a, b) -> a.length() - b.length()).forEach(c -> System.out.println(c));
		
		System.out.println("----------------------");
		System.out.println("Sorting the cities by names: ");
		
		cities.stream().sorted().forEach(c -> System.out.println(c));

	}

}
