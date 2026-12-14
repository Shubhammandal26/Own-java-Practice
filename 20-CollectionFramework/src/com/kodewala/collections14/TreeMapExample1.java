package com.kodewala.collections14;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample1 {

	public static void main(String[] args) 
	{
		TreeMap<Employees, String> map = new TreeMap<Employees, String>();
		
		map.put(new Employees(101, "Shubham", "Learner"), "Shubham");
		map.put(new Employees(102, "Amit", "Tester"), "Amit");
		map.put(new Employees(103, "Rohit", "Manager"), "Rohit");
		map.put(new Employees(104, "Mohit", "Consultant"), "Mohit");
		map.put(new Employees(105, "Chandan", "HR"), "Chandan");
		
		System.out.println("Total Employees: " + map.size());
		
		for(Map.Entry<Employees, String> emp: map.entrySet())
		{
			System.out.println("Employee ID: " + emp.getKey().employeeId + ", " + emp.getValue());
		}
		

	}

}
