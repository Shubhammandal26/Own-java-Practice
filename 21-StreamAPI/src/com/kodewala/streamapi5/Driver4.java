package com.kodewala.streamapi5;

public class Driver4 {

	public static void main(String[] args) 
	{
		// Find the first non-repeating character from the given string
		
		String word = "swiss";
		
		Character output = word.chars().mapToObj(c -> (char) c).filter(c -> word.indexOf(c) == word.lastIndexOf(c)).findFirst().get();
		System.out.println(output);

	}

}
