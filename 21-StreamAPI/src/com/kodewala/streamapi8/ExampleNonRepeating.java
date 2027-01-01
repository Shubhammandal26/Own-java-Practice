package com.kodewala.streamapi8;

public class ExampleNonRepeating {

	public static void main(String[] args) 
	{
		// Task -> Find the first non-repeating character
		
		String words = "swiss";
		
		 Character word = words.chars().mapToObj(c -> (char) c).filter(c -> words.indexOf(c) == words.lastIndexOf(c)).findFirst().get();
		 System.out.println(word);
		 
//		 Task -> Find the second non-repeating character
		 
		Character result = words.chars().mapToObj(n -> (char) n).filter(m -> words.indexOf(m) == words.lastIndexOf(m)).skip(1).findFirst().get();
        System.out.println(result);
	}

}
