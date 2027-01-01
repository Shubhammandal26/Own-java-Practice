package com.kodewala.streamapi8;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ExampleReversed {

	public static void main(String[] args) 
	{
		// Reverse each word in a sentence
		String sentence = "Kodewala is Java Training Academy";
		
		String result = Arrays.stream(sentence.split(" ")).map(word -> new StringBuilder(word).reverse().toString()).collect(Collectors.joining(" "));
		System.out.println(result);

	}

}
