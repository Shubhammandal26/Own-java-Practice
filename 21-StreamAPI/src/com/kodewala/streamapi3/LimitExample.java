package com.kodewala.streamapi3;

import java.util.Arrays;
import java.util.List;

public class LimitExample 
{
	public static void main(String[] args) 
	{
		List<String> stringList = Arrays.asList("one", "two", "three", "one");
		
		stringList.stream().limit(2) // take only first 2 elements
		.forEach(n -> System.out.println(n));
		
	}

}
