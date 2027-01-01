package com.kodewala.streamapi8;



public class Driver4 {

	public static void main(String[] args) 
	{
		// Find the first repeating character
		
		String words = "swiss";
		
		Character result = words.chars().mapToObj(c -> (char) c).
		 filter(r -> words.indexOf(r) != words.lastIndexOf(r)).
		 findFirst().get();
		
		System.out.println(result);
        
	}

}
