package com.kodewala.streamapi5;

import java.util.Arrays;
import java.util.List;

public class Driver2 {

	public static void main(String[] args)
	{
		// find first string starting with R in list of string
		
		List<String> names = Arrays.asList("Raj", "Rahul", "Veer", "Vivek", "Rudy");
		
		 String list = names.stream().filter(r -> r.startsWith("R")).findFirst().get();
		 System.out.println(list);

	}

}
