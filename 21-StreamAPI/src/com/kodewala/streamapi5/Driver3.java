package com.kodewala.streamapi5;

import java.util.Arrays;
import java.util.List;


public class Driver3 {

	public static void main(String[] args) 
	{
		// find the element start with "M"
		
		List<String> names = Arrays.asList("Rahul", "Raj", "Mehul", "Vivek", "Misti");
		
		  boolean name = names.stream().anyMatch(m -> m.startsWith("M"));
		 System.out.println(name);

	}

}
