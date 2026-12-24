package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class Driver3 {

	public static void main(String[] args) 
	{
		// flatMap -> convert 2D into 1D
		
		List<List<String>> cities = Arrays.asList(Arrays.asList("Bengaluru", "Pune", "Ahmedabad", "Chennai", "Jamshedpur"),
				Arrays.asList("Kolkata", "Bhubaneswar","Visakhapatnam", "Thiruvananthapuram", "Ranchi"),
				Arrays.asList("Mumbai", "Lucknow", "New Delhi", "Jaipur", "Kochi"),
				Arrays.asList("Coorg", "Bhopal", "Nagpur", "Indoor", "Surat"));
		
		System.out.println(cities);
		
		cities.stream().flatMap(city -> city.stream()).filter(city -> city.startsWith("B")).forEach(c -> System.out.println(c));

	}

}
