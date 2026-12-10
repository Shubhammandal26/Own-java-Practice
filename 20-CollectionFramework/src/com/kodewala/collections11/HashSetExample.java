package com.kodewala.collections11;

import java.util.HashSet;

public class HashSetExample {

	public static void main(String[] args) 
	{
		HashSet<Employee> set = new HashSet<Employee>();
		
		set.add(new Employee(101));
		set.add(new Employee(101));
		
		System.out.println(set.size());  // 1

	}

}
