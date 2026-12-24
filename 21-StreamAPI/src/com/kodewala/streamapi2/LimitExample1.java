package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class LimitExample1 {

	public static void main(String[] args) 
	{
		List<Integer> transactions = Arrays.asList(500, 1000, 1500, 2000, 2500, 3000, 3500, 4000);
		
//		Print first 5 number
		transactions.stream().limit(5).forEach(n -> System.out.println(n));
	}

}
