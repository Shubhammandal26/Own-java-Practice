package com.kodewala.streamapi5;

import java.util.Arrays;

import java.util.List;
import java.util.Optional;

public class ExampleMax {

	public static void main(String[] args) 
	{
		// Find Highest Salary
		
		List<Integer> salaries = Arrays.asList(25000, 35000, 45000, 28000, 50000, 30000);
		
		 Optional<Integer> highestSalary = salaries.stream().max((a, b) -> a.compareTo(b));
		 System.out.println(highestSalary.get());

	}

}
