package com.kodewala.streamapi6;

import java.util.Map;
import java.util.stream.Collectors;

public class ExampleFrequency {

	public static void main(String[] args) 
	{
		// Task -> Count the frequency of each character in a string
		
		String input = "banana";
		
//	  Map<Object, Long> freq = input.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
//	  System.out.println(freq);
		
	  Map<Object, Long> freq = input.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		System.out.println(freq);

	}

}
