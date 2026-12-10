package com.kodewala.collections11;

import java.util.TreeSet;

public class Driver1 {

	public static void main(String[] args) 
	{
		TreeSet<Product> products = new TreeSet<Product>();
		
		products.add(new Product(100, "Mobile"));
		products.add(new Product(100, "Laptop"));
		products.add(new Product(100, "Mobile"));
		products.add(new Product(100, "Keyboard"));
		
		
		
		System.out.println(products.size());

	}

}

class Product implements Comparable<Product>
{
	int price;
	String name;
	
	Product(int price, String name)
	{
		this.price = price;
		this.name = name;
	}
	@Override
	public int compareTo(Product p)
	{
		int result =  Integer.compare(this.price, p.price);
		
		if(result == 0)
		{
			return this.name.compareTo(p.name);
		}
		return result;
	}
}
