package com.kodewala.collections13;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Driver2 {

	public static void main(String[] args)
	{
		HashMap<Integer, Employee> employees = new HashMap<Integer, Employee>();
		
		employees.put(101, new Employee(101, "Rahul", "Management", 25000));
		employees.put(102, new Employee(102, "Rohit", "Lawer", 15000));
		employees.put(103, new Employee(103, "Amit", "IT", 35000));
		
		System.out.println("Employee Details: " + employees.get(102));
		
		Employee emp = employees.get(102);
		if(emp != null)
		{
			emp.setSalary(20000);
		}
		System.out.println("Employee Update Salary: " + employees.get(102));

		employees.remove(103);
		
		System.out.println("\nEmployee List:");

        for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // Total employees
        System.out.println("\nTotal Employees: " + employees.size());

	}

}

 class Employee
 {
	 int id;
	 String name;
	 String department;
	 int salary;
	 public Employee(int id, String name, String department, int salary)
	 {
		super();
		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
	 }
	 
	 public void setSalary(int salary) {
	        this.salary = salary;
	    }

	    @Override
	    public String toString() {
	        return "Employee{id=" + id +
	                ", name='" + name +
	                "', department='" + department +
	                "', salary=" + salary + "}";
	    }
	 
	 @Override
	 public int hashCode() {
		return Objects.hash(department, id, name, salary);
	 }
	 
	 @Override
	 public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Objects.equals(department, other.department) && id == other.id && Objects.equals(name, other.name)
				&& salary == other.salary;
	 }
	 
	 
 }