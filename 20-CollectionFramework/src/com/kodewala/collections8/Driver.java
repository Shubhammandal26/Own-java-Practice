package com.kodewala.collections8;

import java.util.HashSet;
import java.util.Set;

public class Driver {

	public static void main(String[] args)
	{
		Customer cus1 = new Customer("Pappu", "Sharma", "pappu@gmail.com");
		Customer cus2 = new Customer("Mohit", "Kumar", "mohit@gmail.com");
		Customer cus3 = new Customer("Aman", "Jena", "jena@gmail.com");
		Customer cus4 = new Customer("Mohit", "Kumar", "mohit@gmail.com");
		
		Set<Customer> set = new HashSet<Customer>();
		
		set.add(cus1);
		set.add(cus2);
		set.add(cus3);
		set.add(cus4);
		
		System.out.println(cus2.equals(cus4));
		System.out.println(set.size());

	}

}
