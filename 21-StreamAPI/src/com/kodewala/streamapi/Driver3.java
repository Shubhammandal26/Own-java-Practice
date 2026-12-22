package com.kodewala.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver3 {

	public static void main(String[] args) 
	{
		List<Integer> numbers = Arrays.asList(50, 10, 40, 20, 30);
		
		List<Integer> result  = numbers.stream().filter(number -> number > 20).sorted().collect(Collectors.toList());
		
		System.out.println(result);

	}

}
