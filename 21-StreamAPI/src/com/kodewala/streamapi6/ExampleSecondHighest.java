package com.kodewala.streamapi6;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ExampleSecondHighest {

	public static void main(String[] args)
	{
		// Task -> Find the second Highest number in a list
		
		List<Integer> nums = Arrays.asList(10, 20, 30, 40, 50);
		
		Optional<Integer> secondMax = nums.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        System.out.println("Second Highest: " + secondMax.get());
	}

}
