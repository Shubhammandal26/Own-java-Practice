package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class Driver4 {

	public static void main(String[] args) 
	{
		// limit will only print first n element
		
		List<String> cities = Arrays.asList("Bengaluru", "Pune", "Ahmedabad", "Chennai", "Jamshedpur");
		
//		cities.stream().limit(2).forEach(n -> System.out.println(n)); // n -> 2 Bengaluru, Pune
		
//		skip will skip first n element
		cities.stream().skip(2).forEach(n -> System.out.println(n)); // Ahmedabad , Chennai , Jamshedpur
		
		

	}

}
