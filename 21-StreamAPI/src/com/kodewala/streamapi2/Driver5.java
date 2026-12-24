package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Driver5 {

	public static void main(String[] args) 
	{
		// Second Highest salary , Nth, 3rd Highest salary
		
		List<Integer> salaries = Arrays.asList(25000, 300000, 35000, 40000, 45000,
				28000, 32000, 38000, 42000, 44000,
				22000, 27000, 33000, 39000, 50000,
				26000, 31000, 36000, 44000, 55000);
		
//		Second Highest salary
		salaries.stream().distinct().sorted((a, b) -> b.compareTo(a)).skip(1).limit(1).forEach(n -> System.out.println(n));
		
//		3rd Highest Salary
		salaries.stream().distinct().sorted((a, b) -> b.compareTo(a)).skip(2).limit(1).forEach(n -> System.out.println(n));
		
//		Nth highest
		int n = 3;
		salaries.stream().distinct().sorted(Comparator.reverseOrder()).skip(n-1).limit(1).forEach(System.out::println);

	}

}
