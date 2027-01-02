package com.kodewala.streamapi9;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseExample {

	public static void main(String[] args) 
	{
		// Reverse a String
		
		String words = "Java";
		
		String result = Arrays.stream(words.split(" ")).map(w -> new StringBuilder(w).reverse().toString()).collect(Collectors.joining(" "));
		System.out.println(result);
	}

}
