package com.kodewala.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver2 {

	public static void main(String[] args) 
	{
		List<Integer> salaries = Arrays.asList(20000, 35000, 45000, 25000, 60000, 30000);
		
		List<Double> result = salaries.stream().filter(salary -> salary > 30000).map(salary -> salary * 1.1).collect(Collectors.toList());
		
		System.out.println(result);
	}

}
