package com.kodewala.streamapi8;

public class Driver1 {

	public static void main(String[] args)
	{
		// Task -> Find first non-repeating character in string
		
		String str = "HelloH";
		
		Character firstNonRepeat = str.chars().mapToObj(c -> (char) c).
				filter(ch -> str.indexOf(ch) == str.lastIndexOf(ch)).findFirst().orElse(null);
		
		System.out.println(firstNonRepeat);

	}

}
