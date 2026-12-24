package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class Driver2 {

	public static void main(String[] args) 
	{
		List<String> cities = Arrays.asList("Bengaluru", "Pune", "Ahmedabad", "Chennai", "Mumbai", "Kolkata", "Bhubaneswar",
				"Visakhapatnam", "Thiruvananthapuram","Bengaluru", "Pune", "Ahmedabad", "Chennai", "Mumbai", "Kolkata", "Bhubaneswar","Jamshedpur");
		
//		Distinct remove duplicate
		cities.stream().distinct().forEach(n -> System.out.println(n));

	}

}
