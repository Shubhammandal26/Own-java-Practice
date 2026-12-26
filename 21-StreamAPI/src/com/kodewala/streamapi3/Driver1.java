package com.kodewala.streamapi3;

import java.util.Arrays;
import java.util.List;

public class Driver1 {

	public static void main(String[] args) 
	{
		// Find the Nth Highest salary
		
		List<Integer> salaries = Arrays.asList( 30000, 50000, 40000, 50000, 60000, 30000, 70000);
		
		int n = 3;
		salaries.stream().distinct().sorted((a, b) -> b.compareTo(a)).skip(n -1).limit(1).forEach(s -> System.out.println(s));

	}

}
