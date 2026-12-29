package com.kodewala.streamapi5;

import java.util.Arrays;
import java.util.List;

public class ExampleAnyMatch {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		List<Integer> orderAmounts = Arrays.asList(2500, 5000, 8000, 12000, 4500, 7000);
		
		 boolean output = orderAmounts.stream().anyMatch(o -> o > 10000);
		 
		 System.out.println(output);

	}

}
