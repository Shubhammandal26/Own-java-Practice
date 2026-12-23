package com.kodewala.streamapi1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver2 {

	public static void main(String[] args) 
	{
//		Convert all names into uppercase
		List<String> names = Arrays.asList("rahul", "amit", "priya", "sneha");
		
		List<String> result = names.stream().map(n -> n.toUpperCase()).collect(Collectors.toList());
		System.out.println(result);

	}

}
