package com.kodewala.streamapi3;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class PeekExample {

	public static void main(String[] args) 
	{
		List<String> list = Arrays.asList("abc", "def");
		
		Stream<String> peeked	= list.stream().peek(value -> System.out.println("Peeking: " + value));
		
		peeked.forEach(value -> System.out.println("Final: " + value));

	}

}
