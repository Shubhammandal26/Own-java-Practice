package com.kodewala.streamapi8;

import java.util.Map;
import java.util.stream.Collectors;

public class ExampleFrequency {

	public static void main(String[] args) 
	{
		//Task -> count frequency of each words
		String words = "apple";
		
		 Map<Object, Long> output = words.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
         System.out.println(output);
		
		words.chars().forEach(a -> System.out.println(a)); // 97, 112, 112, 108, 101
		words.chars().mapToObj(c -> (char) c).forEach(n -> System.out.println(n)); // a p p l e
	}

}
