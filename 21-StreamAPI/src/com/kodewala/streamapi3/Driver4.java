package com.kodewala.streamapi3;

import java.util.Arrays;
import java.util.List;

public class Driver4 {

	public static void main(String[] args) 
	{
		List<Integer> employeeIds = Arrays.asList(201, 202, 203, 204, 205, 206, 207, 208);
		
		employeeIds.stream().distinct().
		skip(2).  // skip first 2
		limit(3). // display 3
		forEach(s -> System.out.println(s));

	}

}
