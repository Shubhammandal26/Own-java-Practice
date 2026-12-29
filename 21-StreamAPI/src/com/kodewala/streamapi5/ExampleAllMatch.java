package com.kodewala.streamapi5;

import java.util.Arrays;
import java.util.List;

public class ExampleAllMatch {

	public static void main(String[] args)
	{
		// Check whether all employees have salaries greater than ₹20,000
		
		List<Integer> salaries = Arrays.asList(25000, 35000, 45000, 28000, 50000, 30000);
		
		 boolean salary = salaries.stream().allMatch(s -> s > 20000);
		 System.out.println(salary);

	}

}
