package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class FlatMapExample2 {

	public static void main(String[] args) 
	{
		List<List<String>> subjects = Arrays.asList(Arrays.asList("Java", "SQL"),
				Arrays.asList("Spring Boot", "Hibernate"),
				Arrays.asList("HTML", "CSS", "JavaScript"));
		
		subjects.stream().flatMap(subject -> subject.stream()).forEach(s -> System.out.println(s));
		
		

	}

}
