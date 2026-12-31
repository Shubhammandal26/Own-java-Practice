package com.kodewala.streamapi6;

import java.util.Arrays;
import java.util.List;

public class Driver4 {

	public static void main(String[] args) 
	{
		List<String> names = Arrays.asList("Bangalore", "BTM", "Bombay");
		names.stream().filter(n -> {
			System.out.println("Filtering: " + n);
			return n.startsWith("B");
		}).map(n ->{
			System.out.println("Mapping: " + n);
			return n.toUpperCase();
		}).forEach(word -> System.out.println(word));

	}

}
