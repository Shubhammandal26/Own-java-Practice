package com.kodewala.streamapi;


import java.util.Arrays;

import java.util.List;
import java.util.stream.Collectors;

public class Driver {

	public static void main(String[] args)
	{
		List<String> list = Arrays.asList("Jamshedpur", "Bhubaneswar", "Ahmedabad", "Mumbai", "Coorg", "Bengaluru");
		
//		intermediate operator taken stream as an input and apply processing logic and return another stream
//		Terminal operations trigger the execution of the stream pipeline and produce the final result.
		
//		Task --> find(filter()) city with length 9
		List<String> result = list.stream().filter(city -> city.length() > 9).collect(Collectors.toList());
		
		System.out.println(result);
		

	}

}
