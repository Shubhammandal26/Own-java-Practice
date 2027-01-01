package com.kodewala.streamapi8;

import java.util.Arrays;
import java.util.List;

public class ExampleSum {

	public static void main(String[] args) 
	{
		// Task -> Find the sum of squares of even numbers
		
		List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
		
		 int sum = nums.stream().filter(n -> n % 2 == 0).mapToInt(n -> n * n).sum();
         System.out.println("Sum Of Square Of Even Numbers: " + sum);
	}

}
