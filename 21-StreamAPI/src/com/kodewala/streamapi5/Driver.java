package com.kodewala.streamapi5;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Driver {

	public static void main(String[] args)
	{
		// Task - Grouping each word by length
		
		List<String> cities = Arrays.asList("Pune", "GGN", "Goa", "Mumbai", "Hyderabad", "Chennai", "Kolkata", "Bengaluru", "Raipur", "Jaipur");
		
		Map<Object, List<String>> city = cities.stream().collect(Collectors.groupingBy(w -> w.length()));
		System.out.println(city);

	}

}
