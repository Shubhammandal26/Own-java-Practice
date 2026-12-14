package com.kodewala.collections13;

import java.util.HashMap;
import java.util.Map;

public class Driver1 {

	public static void main(String[] args) 
	{
  
		HashMap<Integer, String> employee = new HashMap<Integer, String>();
		
		employee.put(101, "Amit");
		employee.put(102, "Rahul");
		employee.put(103, "Priya");
		employee.put(104, "Sneha");
		
		System.out.println("Employee Name: " + employee.get(102)); // Amit
		System.out.println("Employee 103 Exist: " + employee.containsKey(103)); // true
		System.out.println(employee.replace(102, "Rohit"));
		System.out.println(employee.remove(104));
		for (Map.Entry<Integer, String> entry : employee.entrySet())
		
		{
		    System.out.println(entry.getKey() + " = " + entry.getValue());
		}
		System.out.println("Total Employee: " + employee.size());

	}

}


