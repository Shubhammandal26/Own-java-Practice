package com.kodewala.streamapi8;

import java.util.Arrays;
import java.util.List;

public class ExampleHighestSalary {

	public static void main(String[] args) 
	{
		// Task -> Find HIghest, second Highest, Nth Highest salary
		
		List<Integer> salaries = Arrays.asList( 15000, 25000, 18000, 30000, 20000, 35000, 25000, 40000, 18000, 50000);
		
//		Highest salary
		salaries.stream().distinct().sorted((a, b) -> b.compareTo(a)).limit(1).forEach(s -> System.out.println(s));
		
//		second Highest salary
		salaries.stream().distinct().sorted((a, b) -> b.compareTo(a)).skip(1).limit(1).forEach(s -> System.out.println(s));
		
//		Nth Highest salary
		int n = 4;
		salaries.stream().distinct().sorted((a, b) -> b.compareTo(a)).skip(n-1).limit(1).forEach(s -> System.out.println(s));

	}

}
