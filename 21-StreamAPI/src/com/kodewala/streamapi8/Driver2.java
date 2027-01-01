package com.kodewala.streamapi8;

public class Driver2 {

	public static void main(String[] args) 
	{
		// Find the first non-repeating character in a String
		String strs = "javaj";
		
		Character nonRepeating = strs.chars().mapToObj(c -> (char) c).filter(c -> strs.indexOf(c) == strs.lastIndexOf(c)).findFirst().get();
         System.out.println(nonRepeating);
	}

}
