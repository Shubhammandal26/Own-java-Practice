package com.kodewala.streamapi6;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ExampleSort {

	public static void main(String[] args) 
	{
		// Task -> Sort a list of strings by length
		List<String> words = Arrays.asList("banana", "apple", "kiwi", "grape");
		words.stream().sorted(Comparator.comparingInt(w -> w.length())).forEach(word -> System.out.println(word));

	}

}
