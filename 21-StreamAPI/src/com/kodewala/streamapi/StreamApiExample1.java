package com.kodewala.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamApiExample1 {

	public static void main(String[] args) 
	{
		List<String> items = Arrays.asList("Kodewala", "Academy", "Java", "Spring", "Stream");
		
		List<String> result  =  items.stream().filter(item -> item.length() > 5)
				.map(item -> item.toUpperCase()).collect(Collectors.toList());
		
		result.forEach(r -> System.out.println(r));
		
		
		

	}

}
