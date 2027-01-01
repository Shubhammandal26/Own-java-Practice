package com.kodewala.streamapi8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Driver {

	public static void main(String[] args) 
	{
		// Task -> Group strings by their length
		
		List<String> words = Arrays.asList("one", "three", "five", "four", "six");
		
		 Map<Object, List<String>> grouped = words.stream().collect(Collectors.groupingBy(s -> s.length()));
		 
		 System.out.println(grouped);

	}

}
