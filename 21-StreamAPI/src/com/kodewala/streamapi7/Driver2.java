package com.kodewala.streamapi7;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Driver2 {

	public static void main(String[] args) 
	{
		// Task -> Find the highest && second salary from the given list of employees
		
		Employees emp1 = new Employees("Rahul", 25000);
		Employees emp2 = new Employees("Amit", 45000);
		Employees emp3 = new Employees("Priya", 35000);
		Employees emp4 = new Employees("Sneha", 55000);
		Employees emp5 = new Employees("Rohit", 30000);
		Employees emp6 = new Employees("Neha", 65000);
		Employees emp7 = new Employees("Vikash", 40000);
		Employees emp8 = new Employees("Ankit", 75000);
		Employees emp9 = new Employees("Pooja", 50000);
		Employees emp10 = new Employees("Karan", 60000);
		
		List<Employees> salaries = Arrays.asList(emp1, emp2, emp3, emp4, emp5, emp6, emp7, emp8, emp9, emp10 );
		
		salaries.stream().sorted(Comparator.comparing(Employees:: getSalary).reversed()).skip(1)
		.limit(1)
		.forEach(s -> System.out.println(s.name + ", " + s.salary));  // 2nd Highest salary
		
		
		
//		Employees highestSalary = salaries.stream().max(Comparator.comparing(Employees::getSalary)).get();
//		System.out.println(highestSalary.getName() + ", " + highestSalary.getSalary());

	}

}

 class Employees
 {
	 String name;
	 int salary;
	 
	 Employees(String name, int salary)
	 {
		 this.name = name;
		 this.salary = salary;
	 }
	 
	 public void setName(String name)
	 {
		 this.name = name;
	 }
	 public void setSalary(int salary)
	 {
		 this.salary = salary;
	 }
	 
	 public int getSalary()
	 {
		 return salary;
	 }
	 
	 public String getName()
	 {
		 return name;
	 }
 }
