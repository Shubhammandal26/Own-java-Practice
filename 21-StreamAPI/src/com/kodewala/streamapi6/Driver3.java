package com.kodewala.streamapi6;

import java.util.Arrays;
import java.util.List;

public class Driver3 {

	public static void main(String[] args) 
	{
		// combine element  into single value
		
		List<Integer> list = Arrays.asList(1, 2, 3, 4);
		
		Integer sum = list.stream().reduce(0, (a,b) -> a + b);
		System.out.println(sum);

	}

}
