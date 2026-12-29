package com.kodewala.streamapi5;

import java.util.Arrays;
import java.util.List;

public class ExampleReduce {

	public static void main(String[] args) 
	{
		// Find the total revenue generated from all orders using Stream API
		
		List<Integer> orderAmount = Arrays.asList(500, 1200, 800, 2500, 3000, 700, 1500);
		
		 Integer sum = orderAmount.stream().reduce(0, (a , b) -> a + b);
		 System.out.println(sum);

	}

}
