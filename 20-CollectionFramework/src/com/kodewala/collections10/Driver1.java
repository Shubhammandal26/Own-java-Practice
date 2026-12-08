package com.kodewala.collections10;

import java.util.TreeSet;

public class Driver1 {

	public static void main(String[] args) 
	{
		Employee emp1 = new Employee(101, "Ram", 36000);
		Employee emp2 = new Employee(102, "Ramu", 18500);
		Employee emp3 = new Employee(103, "Pappu", 19000);
		Employee emp4 = new Employee(104, "Ritesh", 11000);
		Employee emp5 = new Employee(105, "Shivam", 20000);
		Employee emp6 = new Employee(106, "Amit", 19000);
		
		TreeSet<Employee> emp = new TreeSet<Employee>();
		
		emp.add(emp1);
		emp.add(emp2);
		emp.add(emp3);
		emp.add(emp4);
		emp.add(emp5);
		emp.add(emp6);
		
		for(Employee e: emp)
		{
			System.out.println(e.salary);
		}

	}

}
