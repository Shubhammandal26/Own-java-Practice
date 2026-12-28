package com.kodewala.streamapi4;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Driver {

	public static void main(String[] args)
	{
		// Task - Find the Duplicate from the given list of String
		
		List<String> cities = Arrays.asList("Bengaluru", "Pune", "Hyderabad", "Chennai", "Kolkata", "Pune", "Bengaluru", "Hyderabad");
		
		Set<String> set = new HashSet<String>();
		
		 List<String> duplicate = cities.stream().filter(city -> !set.add(city)).collect(Collectors.toList());
		 System.out.println(duplicate);
		
//		 for(String city: cities)
//		 {
//			boolean isAdded = set.add(city);
//			if(isAdded == false)
//			{
//				System.out.println(city);
//			}
//		 }

	}

}
