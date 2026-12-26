package com.kodewala.streamapi3;

import java.util.Arrays;
import java.util.List;

public class ConvertExample {

	public static void main(String[] args)
	{
		List<String> list = Arrays.asList("10", "20", "30");
		
		list.stream().mapToInt(s -> Integer.parseInt(s)) // Lambda to convert String to int
		.forEach(n -> System.out.println(n));
		
		System.out.println("Converting to Double");
		
		list.stream().mapToDouble(d -> Double.parseDouble(d))
		.forEach(p -> System.out.println(p));
		
		System.out.println("Converting to Long");
		
		list.stream().mapToLong(l -> Long.parseLong(l)).forEach(m -> System.out.println(m));

	}

}
