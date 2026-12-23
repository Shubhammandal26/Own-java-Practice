package com.kodewala.streamapi1;

import java.util.Arrays;
import java.util.List;

public class Driver6 {

	public static void main(String[] args)
	{
		List<String> names = Arrays.asList("Rahul", "Amit", "Priya", "Sneha", "Rohit", "Neha");
		
		names.stream().flatMap(name -> Arrays.stream(name.split(" "))).forEach(s-> System.out.println(s));

	}

}
