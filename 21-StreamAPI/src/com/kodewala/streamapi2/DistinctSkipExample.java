package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class DistinctSkipExample {

	public static void main(String[] args) 
	{
		List<Integer> transactions = Arrays.asList(500, 1000, 500, 1500, 1000, 2000, 2500, 1500);
		
//		first 3 unique transactions
		
//		transactions.stream().distinct().limit(3).forEach(t -> System.out.println(t));
		
		transactions.stream().distinct().skip(2).forEach(t -> System.out.println(t));
		

	}

}
