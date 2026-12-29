package com.kodewala.streamapi5;

import java.util.Arrays;
import java.util.List;

public class ExampleCount {

	public static void main(String[] args) 
	{
		// Task -> Find employee earn more than 30000
		
		List<Integer> salaries = Arrays.asList(25000, 35000, 45000, 28000, 50000, 30000, 60000);
		
		 Long counting = salaries.stream().filter(s -> s > 30000).count();
		 
		 System.out.println(counting);

	}

}
