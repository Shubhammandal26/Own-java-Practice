package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class LimitExample2 {

	public static void main(String[] args) 
	{
		List<Integer> transactions = Arrays.asList(500, 1000, 1500, 2000, 2500, 3000, 3500, 4000);
		
//		Print first 3 transactions
		
		transactions.stream().skip(3).forEach(t -> System.out.println(t));

	}

}
