package com.kodewala.streamapi7;

public class Driver {

	public static void main(String[] args)
	{
		// Task -> Find the second non-repeating character
		String str = "swiss";
		
		Character rep = str.chars().mapToObj(c -> (char) c).filter(s -> str.indexOf(s) == str.lastIndexOf(s)).skip(1).findFirst().get();
		System.out.println(rep);

	}

}
