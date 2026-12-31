package com.kodewala.streamapi7;

public class Driver1 {

	public static void main(String[] args) 
	{
		// Task -> Find first non-repeating character
		String words = "swiss";
		
	   Character result = words.chars().mapToObj(c -> (char) c).filter(w -> words.indexOf(w) == words.lastIndexOf(w)).findFirst().get();
	    System.out.println(result);

	}

}
