package com.kodewala.collections14;

import java.util.Objects;

public class Employees implements Comparable<Employees>
{
	int employeeId;
	String employeeName;
	String department;
	
	Employees(int employeeId, String employeeName, String department)
	{
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.department = department;
	}
	
	@Override
	public int hashCode()
	{
		return Objects.hash(employeeId);
	}
	
	@Override
	public boolean equals(Object obj)
	{
		Employees e = (Employees) obj;
		return Objects.equals(this.employeeId, e.employeeId);
	}

	@Override
	public int compareTo(Employees o) 
	{
		return Integer.compare(this.employeeId, o.employeeId);
	}

	@Override
	public String toString() {
		return "Employees [employeeId=" + employeeId + ", employeeName=" + employeeName + ", department=" + department
				+ "]";
	}
  }
