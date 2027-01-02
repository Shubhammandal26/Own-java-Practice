package com.kodewala.streamapi9;

import java.util.Arrays;
import java.util.Comparator;

public class LongestSentenceExample {

	public static void main(String[] args)
	{
		// Find the longest word in a sentence using Stream API
		String sentence = "Java is a powerful programming language";
		
		String longest = Arrays.stream(sentence.split(" ")).max(Comparator.comparing(String::length)).get();
        System.out.println(longest);
	}

}
