package com.kodewala.collections8;

public class Customer 
{
	String firstName;
	String lastName;
	String email;
	
	public Customer(String firstName, String lastName, String email) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}
	
	@Override
	public boolean equals(Object obj)
	{
		Customer c = (Customer)obj;
		return c.firstName.equals(this.firstName) && c.lastName.equals(this.lastName) && c.email.equals(this.email);
	}
	
//	If we override only equals() but not hashCode(), 
//	HashSet may fail to identify logically equal objects because 
//	they can have different hash codes and be placed in different buckets. 
//	Therefore, both objects may be accepted.
//	
	public int hashCode()
	{
		return this.firstName.hashCode() + this.lastName.hashCode() + this.email.hashCode();
	}
	

}
