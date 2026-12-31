package com.kodewala.streamapi6;

import java.util.Arrays;

public class ExampleMin {

	public static void main(String[] args)
	{
		// using min()
		
		Integer minValue = Arrays.asList(10, 5, 20).stream().min((a, b) -> a - b).get();
		System.out.println(minValue);

	}

}
