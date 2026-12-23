package com.kodewala.streamapi1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver {

	public static void main(String[] args)
	{
//		Find out even number from given list of integer and then multiply by 5.
//		Also you can count the number as well
		
		List<Integer> input = Arrays.asList(2, 3, 4, 6, 8, 4, 1, 6, 4, 3);
		
		List<Integer> output = input.stream().filter(n -> n % 2 == 0).map(n -> n*5).collect(Collectors.toList());
		
		System.out.println(output);
		
		input.stream().filter(n -> n % 2 == 0).map(n -> n*5).forEach(n -> System.out.println(n));
		
		long total = input.stream().filter(n -> n % 2 == 0).map(n -> n*5).count();
		System.out.println(total);

	}

}
