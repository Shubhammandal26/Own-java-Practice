package com.kodewala.streamapi8;

public class Driver3 {

	public static void main(String[] args) 
	{
		// Find the second non-repeating character.
		String strs = "helloh";
		
		Character result = strs.chars().mapToObj(c -> (char) c).filter(c -> strs.indexOf(c) == strs.lastIndexOf(c)).skip(1).findFirst().get();
         System.out.println(result);
	}

}
