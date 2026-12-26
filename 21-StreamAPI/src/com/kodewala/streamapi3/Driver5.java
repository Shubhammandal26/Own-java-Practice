package com.kodewala.streamapi3;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Driver5 {

	public static void main(String[] args) 
	{
		// Nth Highest salary

		List<Integer> salaries = Arrays.asList(30000, 50000, 40000, 50000, 60000, 30000, 70000);

		int n = 3;
		salaries.stream().
		distinct().
		sorted(Comparator.reverseOrder()).
		skip(n-1).
		limit(1).forEach(s -> System.out.println(s));
	}

}
