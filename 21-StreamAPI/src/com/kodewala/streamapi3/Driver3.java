package com.kodewala.streamapi3;

import java.util.Arrays;
import java.util.List;

public class Driver3 {

	public static void main(String[] args) 
	{
		List<Integer> transactionIds = Arrays.asList(101, 102, 103, 102, 104, 105, 106, 104, 107, 108);
		
		transactionIds.stream().distinct().
		skip(4).
		limit(4).
		forEach(d -> System.out.println(d));

	}

}
