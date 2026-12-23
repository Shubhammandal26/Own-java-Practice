package com.kodewala.streamapi1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver1 {

	public static void main(String[] args) 
	{
//		Find all the number Greater than 40
		
		List<Integer> number = Arrays.asList(10, 25, 30, 45, 50, 65, 70);
		
		List<Integer> result = number.stream().filter(n -> n > 40).collect(Collectors.toList());
		System.out.println(result);

	}

}
