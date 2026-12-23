package com.kodewala.streamapi1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver4 {

	public static void main(String[] args) 
	{
//		convert each string into UpperCase using map()
		List<String> words = Arrays.asList("kodewala", "academy", "java");
		
		List<String> result = words.stream().map(word -> word.toUpperCase()).collect(Collectors.toList());
		System.out.println(result);

	}

}
