package com.kodewala.streamapi9;

public class CountingExample {

	public static void main(String[] args) 
	{
		// Count vowels in a String.
		
		String words = "Bengaluru";
		
		 long counting = words.chars().mapToObj(c -> (char) c).filter(c -> "aeiou".indexOf(Character.toLowerCase(c)) != -1).count();
		 System.out.println(counting);

	}

}
