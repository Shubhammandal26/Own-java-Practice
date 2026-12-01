package com.kodewala.collections5;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {

	public static void main(String[] args) 
	{
		HashSet<String> products = new HashSet<String>();
		
		products.add("Laptop");
		products.add("Smartphone");
		products.add("Tablet");
		products.add("Smartphone");
		products.add("Headphones");
		products.add(null);
		
		Iterator<String> itr = products.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
	}

}
