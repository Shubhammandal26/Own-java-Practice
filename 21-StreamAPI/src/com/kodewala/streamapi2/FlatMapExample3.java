package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FlatMapExample3 {

	public static void main(String[] args)
	{
		Map<String, List<String>> employees = new HashMap<String, List<String>>();
		
		employees.put("Rahul", Arrays.asList("Java", "SQL", "Spring"));
		employees.put("Amit", Arrays.asList("Python", "Django"));
		employees.put("Priya", Arrays.asList("Java", "Microservices"));
		
		employees.entrySet().stream().flatMap(entry -> entry.getValue().stream()).forEach(skill -> System.out.println(skill));
		

	}

}
