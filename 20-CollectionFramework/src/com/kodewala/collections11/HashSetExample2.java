package com.kodewala.collections11;

import java.util.HashSet;

public class HashSetExample2 {

	public static void main(String[] args)
	{
	
		HashSet<Customer> cus = new HashSet<Customer>();
		
		cus.add(new Customer(101, "Amit", "amit@gmail.com"));
		cus.add(new Customer(102, "Rahul", "rahul@gmail.com"));
		cus.add(new Customer(101, "Amit Kumar", "amitk@gmail.com"));
		cus.add(new Customer(103, "Shivam", "shivam@gmail.com"));
		cus.add(new Customer(102, "Rahul Sharma", "rahuls@gmail.com"));
		
		System.out.println(cus.size());

	}

}

class Customer
{
	int customerId;
	String customerName;
	String email;
	
	public Customer(int customerId, String customerName, String email) 
	{
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.email = email;
	}
	
	@Override
	public int hashCode()
	{
		return Integer.hashCode(customerId);
	}
	
	@Override
	public boolean equals(Object c)
	{
		Customer custo = (Customer) c;
		return this.customerId == custo.customerId;
	}
	
   }
