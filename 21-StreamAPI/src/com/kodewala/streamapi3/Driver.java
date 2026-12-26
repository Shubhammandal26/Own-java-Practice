package com.kodewala.streamapi3;

import java.util.Arrays;
import java.util.List;

public class Driver {

	public static void main(String[] args) 
	{
//		Task -> find the 2nd Highest salary
		// 1. Remove duplicate
        //  2. sort -> High to  low
		//   3. Skip N
		
		List<Integer> salaries = Arrays.asList( 30000, 50000, 40000, 50000, 60000, 30000, 70000);
		
		salaries.stream().distinct().
		sorted((a, b) -> b.compareTo(a)).
		skip(1).  // skip(2)  for 3rd Highest salary
		limit(1).  // limit(1)
		forEach(s -> System.out.println(s));

	}

}
