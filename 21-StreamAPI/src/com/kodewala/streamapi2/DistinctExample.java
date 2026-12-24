package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class DistinctExample {

	public static void main(String[] args) 
	{
		List<Integer> transactions = Arrays.asList(500, 1000, 500, 1500, 1000, 2000, 2500, 1500);
		
//		Remove duplicate number
		transactions.stream().distinct().forEach(t -> System.out.println(t));

	}

}
