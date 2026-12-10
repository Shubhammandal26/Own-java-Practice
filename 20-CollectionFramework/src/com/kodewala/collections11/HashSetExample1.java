package com.kodewala.collections11;

import java.util.HashSet;

public class HashSetExample1 {

	public static void main(String[] args) 
	{
		HashSet<Employees> hs = new HashSet<Employees>();
		
		hs.add(new Employees("Amit", "EMP101", 45000));
		hs.add(new Employees("Shivam", "EMP102", 55000));
		hs.add(new Employees("Bishu", "EMP103", 30000));
		hs.add(new Employees("Chandan", "EMP104", 35000));
		hs.add(new Employees("Deepak", "EMP105", 34000));
		hs.add(new Employees("Deepak", "EMP106", 34500));
		
		System.out.println(hs.size());
		
		for(Employees e: hs)
		{
			System.out.println(e.name + ", " + e.id + ", " + e.salary);
		}

	}

}

class Employees
{
	String name;
	String id;
	int salary;
	
	public Employees(String name, String id, int salary) {
		super();
		this.name = name;
		this.id = id;
		this.salary = salary;
	}
	
	@Override
	public boolean equals(Object obj)
	{
		if(this == obj)
		{
			return true;
		}
		
		if(obj == null || getClass() != obj.getClass())
		{
			return false;
		}
		Employees emp = (Employees) obj;
		return this.name == emp.name;
	}
	
	@Override
	public int hashCode()
	{
		return name.hashCode();
	}
}
