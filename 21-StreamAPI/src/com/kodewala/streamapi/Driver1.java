package com.kodewala.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver1 {

	public static void main(String[] args) 
	{
		List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50, 60, 70, 80, 90);
		
		List<Integer> result = numbers.stream().filter(number -> number % 2 == 0).map(n -> n *2).collect(Collectors.toList());
		
		System.out.println(result);

	}

}
