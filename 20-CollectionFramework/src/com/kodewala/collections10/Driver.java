package com.kodewala.collections10;

import java.util.TreeSet;

public class Driver {

	public static void main(String[] args) 
	{
		Product p1 = new Product("iphone18", "electronic");
		Product p2 = new Product("iphone18", "electronic");
		Product p3 = new Product("iphone18", "electronic");
		Product p4 = new Product("samsungs20", "electronic");
		Product p5 = new Product("lg22", "electronic");
		
		TreeSet<Product> product = new TreeSet<Product>();
		product.add(p1);
		product.add(p2);
		product.add(p3);
		product.add(p4);
		product.add(p5);
		
		for(Product p: product) 
		{
		System.out.println(p.productName + ", " + p.productTypes);
		}
		
	}
  }
