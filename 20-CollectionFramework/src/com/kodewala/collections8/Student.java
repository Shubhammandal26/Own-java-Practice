package com.kodewala.collections8;

public class Student 
{
	String email;

	public Student(String email) {
		super();
		this.email = email;
	}
	
	@Override
	public boolean equals(Object obj)
	{
	   Student s = (Student)obj;
	   return s.email.equals(s.email);
	}
	
	@Override
	public int hashCode()
	{
		return email.hashCode();
	}

}
