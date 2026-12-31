package com.kodewala.streamapi6;

import java.util.Arrays;
import java.util.List;

public class Driver1 {

	public static void main(String[] args)
	{
		// Convert the stream elements into an array
		
		List<String> names = Arrays.asList("kodewala", "kodewala", "BTM");
		String[] newArray = names.stream().toArray(size -> new String[size]);
		System.out.println(Arrays.toString(newArray));

	}

}
