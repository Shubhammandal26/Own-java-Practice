package com.kodewala.collections7;

import java.util.HashSet;
import java.util.Set;

public class Driver1 {

	public static void main(String[] args)
	{
	  Employee e1 = new Employee("Shubham");
	  Employee e2 = new Employee("Shubham");
	  
	  System.out.println(e1.equals(e2)); // false
	  
	  Set<Employee> set = new HashSet<Employee>();
	  
	  set.add(e1);
	  set.add(e2);
	  System.out.println(set.size()); // 2
     
	}

}

class Employee
{
	String name;

	public Employee(String name) {
		super();
		this.name = name;
	}
	
	@Override
	public boolean equals(Object e2)
	{
		System.out.println("Employee.equals() =======");
		Employee emp2 = (Employee)e2;
		boolean result = emp2.name.equals(this.name);
		return result;
	}
	
	@Override
	public int hashCode()
	{
		int hash = this.name.hashCode();
		return hash;
	}
	
}
