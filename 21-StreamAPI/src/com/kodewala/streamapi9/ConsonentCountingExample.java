package com.kodewala.streamapi9;

public class ConsonentCountingExample {

	public static void main(String[] args) 
	{
		// Count consonants in a String
		String words = "Bengaluru";
		
		long counting = words.chars().mapToObj(c -> (char) c).filter(c -> Character.isLetter(c))
		.filter(c ->"aeiou".indexOf(Character.toLowerCase(c)) == -1).count();
		
		System.out.println(counting);

	}

}
