package com.kodewala.streamapi5;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Driver5 {

	public static void main(String[] args) 
	{
		// find the highest salary from the given list of employee object
		
		Employee emp1 = new Employee("Rahul", 15000);
		Employee emp2 = new Employee("Aman", 20000);
		Employee emp3 = new Employee("Amit", 65000);
		Employee emp4 = new Employee("Shubham", 55000);
		Employee emp5 = new Employee("Khushi", 50000);
		Employee emp6 = new Employee("Misti", 50000);
		
		List<Employee> salaries = Arrays.asList(emp1, emp2, emp3, emp4, emp5, emp6);
		
//		salaries.stream().map(Comparator.comparing(Employee::getSalary)).
		
		salaries.stream().distinct().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(0).limit(1).forEach(s -> System.out.println(s.name + ", " + s.salary));

	}

}

class Employee
{
	String name;
	int salary;
	
	public Employee(String name, int salary)
	{	
		this.name = name;
		this.salary = salary;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	
}
