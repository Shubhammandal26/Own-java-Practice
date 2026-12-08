package com.kodewala.collections10;

public class Employee  implements Comparable<Employee>
{
	int employeeId;
	String employeeName;
	Integer salary;
	
	public Employee(int employeeId, String employeeName, int salary) {
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.salary = salary;
	}

	@Override
	public int compareTo(Employee o) 
	{
		return this.salary.compareTo(o.salary);
	}
	
}
