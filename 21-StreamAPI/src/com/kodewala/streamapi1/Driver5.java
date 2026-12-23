package com.kodewala.streamapi1;

import java.util.Arrays;
import java.util.List;

public class Driver5 {

	public static void main(String[] args) 
	{
		List<String> stringList = Arrays.asList("This is from kodewala", "We are in Bangalore", "Gone with the wind");
		
		stringList.stream().flatMap(sentence -> Arrays.stream(sentence.split(" "))).forEach(word -> System.out.println(word));

	}

}
