package com.kodewala.streamapi4;

import java.util.Map;
import java.util.stream.Collectors;

public class Driver4 {

	public static void main(String[] args) 
	{
		// Task -> Find the frequency of each character
		String str = "Bengaluru";
		
		Map<Object, Long> output = str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		System.out.println(output);

	}

}
