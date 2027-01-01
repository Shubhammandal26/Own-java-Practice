package com.kodewala.streamapi8;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ExampleDistinct {

	public static void main(String[] args) 
	{
		// Task -> Find the duplicate from the given list of cities
		
		List<String> cities = Arrays.asList("Bengaluru", "Chennai", "Chandigarh", "Bengaluru", "Mysore", "Chennai");
		
		Set<String> set = new HashSet<String>();
		
		 List<String> duplicate = cities.stream().filter(city -> !set.add(city)).collect(Collectors.toList());
		 System.out.println(duplicate);

	}

}
