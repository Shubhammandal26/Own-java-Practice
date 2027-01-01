package com.kodewala.streamapi8;

import java.util.Map;
import java.util.stream.Collectors;

public class Driver6 {

	public static void main(String[] args) 
	{
		// Find the frequency of each character
		String words = "apple";
		
		  Map<Object, Long> freq = words.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
          System.out.println(freq);
	}

}
