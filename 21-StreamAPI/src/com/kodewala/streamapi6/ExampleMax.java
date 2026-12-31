package com.kodewala.streamapi6;

import java.util.Arrays;

public class ExampleMax {

	public static void main(String[] args) 
	{
		// using max()
		
		Integer maxValue = Arrays.asList(10, 5, 20).stream().max((a, b) -> a - b).get();
		System.out.println(maxValue);

	}

}
