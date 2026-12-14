package com.kodewala.collections14;

import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

public class Driver {

	public static void main(String[] args) 
	{
		TreeMap<Employee, String> tm = new TreeMap<Employee, String>();
		
		tm.put(new Employee("EMP101", "Mohit"), "Mohit");
		tm.put(new Employee("EMP102", "Rohit"), "Rohit");
		tm.put(new Employee("EMP103", "Amit"),  "Amit");
		tm.put(new Employee("EMP104", "Shivam"), "Shivam");
		tm.put(new Employee("EMP105", "Chandan"), "Chandan");
		
		System.out.println(tm.size());
		
		for(Map.Entry<Employee, String> emp: tm.entrySet())
		{
			System.out.println(emp.getKey().id + ", " + emp.getValue());
		}

	}

}

class Employee implements Comparable<Employee>
{
	String id;
	String name;
	
	Employee(String id, String name)
	{
		this.id = id;
		this.name = name;
	}
	
//	@Override
//	public int hashCode()
//	{
//		return Objects.hash(id, name);
//	}
//	
	@Override
	public boolean equals(Object obj)
	{
	    Employee e = (Employee) obj;
		return Objects.equals(this.id, e.id);
	}
	
	
	@Override
	public int compareTo(Employee o) {
		return this.id.compareTo(o.id);
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}

//	@Override
//	public boolean equals(Object obj) {
//		if (this == obj)
//			return true;
//		if (obj == null)
//			return false;
//		if (getClass() != obj.getClass())
//			return false;
//		Employee other = (Employee) obj;
//		return Objects.equals(id, other.id) && Objects.equals(name, other.name);
//	}
	
}
