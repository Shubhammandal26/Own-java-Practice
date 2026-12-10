package com.kodewala.collections11;

public class Employee 
{
	int id;
	
	Employee(int id)
	{
		this.id = id;
	}
	
	@Override
	public boolean equals(Object obj)
	{
		Employee e = (Employee) obj;
		return this.id == e.id;
	}
	
	
	@Override
	public int hashCode() {
	    return Integer.hashCode(id);
	}

}
