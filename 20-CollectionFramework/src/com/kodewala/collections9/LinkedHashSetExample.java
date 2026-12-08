package com.kodewala.collections9;

import java.util.LinkedHashSet;

public class LinkedHashSetExample {

	public static void main(String[] args) 
	{
		LinkedHashSet<String> electronicItems = new LinkedHashSet<String>();
		
		electronicItems.add("Laptop");
		electronicItems.add("SmartPhone");
		electronicItems.add("SmartsWatch");
		electronicItems.add("SmartPhone");
		
		for(String item: electronicItems)
		{
			System.out.println(item);
		}
		
		System.out.println("\nDoes the set contain 'Laptop'? " + electronicItems.contains("Laptop"));
		
		electronicItems.remove("SmartsWatch");
		System.out.println("\nAfter Removing 'SmartsWatch' ");

		for(String item: electronicItems)
		{
			System.out.println(item);
		}
	}

}
