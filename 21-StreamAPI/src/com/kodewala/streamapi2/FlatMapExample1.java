package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class FlatMapExample1 {

	public static void main(String[] args) 
	{
		List<List<Integer>> numbers = Arrays.asList(Arrays.asList(10, 20, 30),
				Arrays.asList(40, 50),
				Arrays.asList(60, 70, 80));
		
		numbers.stream().flatMap(number -> number.stream()).forEach(n -> System.out.println(n));

	}

}
