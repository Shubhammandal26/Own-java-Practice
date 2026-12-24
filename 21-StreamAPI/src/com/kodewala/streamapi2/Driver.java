package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Driver {

	public static void main(String[] args) 
	{
		List<Integer> numbers = Arrays.asList(100, 10, 90, 20, 80, 30, 70, 40, 60, 50);
		
//		print list in reverse order
//		sorted()
		numbers.stream().sorted(Comparator.reverseOrder()).forEach(n -> System.out.println(n));

	}

}
