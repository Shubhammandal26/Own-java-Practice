package com.kodewala.streamapi5;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Driver1 {

	public static void main(String[] args) 
	{
		List<String> cityNames = Arrays.asList("Bengaluru", "Ahmedabad", "Bhubaneswar", "Kolkata", "Punjab", "Haryana", "Delhi",
				"Jamshedpur", "Chennai", "Kerela", "Pune", "Goa");
		
		 Map<Object, List<String>> city = cityNames.stream().collect(Collectors.groupingBy(n -> n.length()));
		 System.out.println(city);

	}

}
