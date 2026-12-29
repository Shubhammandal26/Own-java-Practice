package com.kodewala.streamapi5;

import java.util.Arrays;
import java.util.List;

public class ExampleNoneMatch {

	public static void main(String[] args) 
	{
		// Check whether no product has stock equal to zero
		
		List<Integer> stock = Arrays.asList(10, 5, 8, 0, 15, 20);
		
		 boolean product = stock.stream().noneMatch(p -> p == 0);
		 System.out.println(product);

	}

}
