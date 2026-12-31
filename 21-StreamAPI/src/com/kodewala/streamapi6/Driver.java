package com.kodewala.streamapi6;

import java.util.Arrays;
import java.util.List;

public class Driver {

	public static void main(String[] args) 
	{
		List<String> names = Arrays.asList("Kodewala", "BTM", "Bangalore");
		
		long name = names.stream().filter(n -> n.startsWith("B")).count();
		System.out.println(name);

	}

}
