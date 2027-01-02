package com.kodewala.streamapi10;

import java.util.Arrays;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class Driver {

	public static void main(String[] args)
	{
		// Employees based questions
		
		Employees emp1 = new Employees("Rahul", "IT", 45000);
		Employees emp2 = new Employees("Amit", "HR", 30000);
		Employees emp3 = new Employees("Priya", "IT", 60000);
		Employees emp4 = new Employees("Sneha", "Finance", 55000);
		Employees emp5 = new Employees("Vikash", "HR", 35000);
		Employees emp6 = new Employees("Neha", "IT", 75000);
		Employees emp7 = new Employees("Rohit", "Finance", 40000);
		Employees emp8 = new Employees("Anjali", "Marketing", 50000);
		Employees emp9 = new Employees("Karan", "IT", 60000);
		Employees emp10 = new Employees("Pooja", "Marketing", 35000);
		Employees emp11 = new Employees("Arjun", "Finance", 65000);
		Employees emp12 = new Employees("Simran", "HR", 45000);
		Employees emp13 = new Employees("Manish", "IT", 30000);
		Employees emp14 = new Employees("Kavita", "Marketing", 55000);
		Employees emp15 = new Employees("Deepak", "Finance", 75000);
		
		List<Employees> employee = Arrays.asList(emp1, emp2, emp3, emp4, emp5, emp6, emp7, emp8,emp9, 
				emp10, emp11, emp12,emp13, emp14, emp15);
		
//		21. Find the employee with the highest salary
		  employee.stream().sorted(Comparator.comparing(Employees::getSalary).reversed()).limit(1).forEach(s -> System.out.println(s.getSalary()));
		
//		22. Find the second-highest employee salary
		  
//		  employee.stream().map(Employees::getSalary).distinct().sorted(Comparator.reverseOrder()).skip(1).limit(1). forEach(System.out::println);
		  
//		23. Find the employee with the lowest salary
		  
//		  employee.stream().distinct().sorted(Comparator.comparing(Employees::getSalary)).limit(1).forEach(e -> System.out.println(e.getSalary()));
		  
//		24. Sort employees by salary
//		     employee.stream().sorted(Comparator.comparing(Employees::getSalary)).forEach(s -> System.out.println(s.getSalary()));
		  
//		25. Sort employees by name
//		     employee.stream().sorted(Comparator.comparing(Employees::getName).reversed()).forEach(n -> System.out.println(n.getName()));
		
//		26. Group employees by department
//		     Map<String, List<Employees>> result = employee.stream().collect(Collectors.groupingBy(Employees::getDepartment));
		     
//		     result.forEach((department, employees) -> { System.out.println(department);employees.forEach(d -> System.out.println(d.getName()));});
		     
		     
//		27. Count employees in each department
		  Map<String, Long> result = employee.stream().collect(Collectors.groupingBy(Employees::getDepartment, Collectors.counting()));
		 System.out.println(result);
		
		     
//		28. Find employees earning more than ₹30,000
		     employee.stream().filter(e -> e.getSalary() > 30000).forEach(e -> System.out.println(e.getName() + ", " + e.getSalary()));
		     
//		29. Calculate the average salary of employees
		     double averageSalary = employee.stream().mapToInt(Employees::getSalary).average().orElse(0.0);
		     System.out.println(averageSalary);
		     
		     
//		30. Find the highest-paid employee in each department
		     
		     

	}

}

class Employees
{
	String name;
	String department;
	int salary;
	
	Employees(String name, String department, int salary)
	{
		this.name = name;
		this.department = department;
		this.salary = salary;
	}
	
	public String getName()
	{
		return name;
	}
	
	public String getDepartment()
	{
		return department;
	}
	
	public int getSalary()
	{
		return salary;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	
}
