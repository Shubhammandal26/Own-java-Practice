package com.kodewala.streamapi4;

import java.util.Arrays;
import java.util.List;


public class Driver3 {

	public static void main(String[] args) 
	{
		// TASK -> Second lowest salary
		List<Integer> salaries = Arrays.asList(25000, 15000, 30000, 45000, 25000, 35000, 50000, 20000, 40000);
		
		 salaries.stream().distinct()
		 .sorted((a,b) -> a.compareTo(b))
		 .skip(1)
		 .limit(1)
		 .forEach(s -> System.out.println(s));
		 

	}

}
