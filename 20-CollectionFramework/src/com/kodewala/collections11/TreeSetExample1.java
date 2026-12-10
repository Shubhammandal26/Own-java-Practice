package com.kodewala.collections11;

import java.util.TreeSet;

public class TreeSetExample1 {

	public static void main(String[] args) 
	{
		TreeSet<Products> set = new TreeSet<Products>();
		
		set.add(new Products(101, "Mobile", 15000));
		set.add(new Products(102, "Laptop", 55000));
		set.add(new Products(103, "Keyboard", 2000));
		set.add(new Products(104, "Mouse", 1000));
		set.add(new Products(105, "Headphones", 2000));
//		set.add(new Product(101, "Mobile", 15000));
		
		System.out.println(set.size());
		
		for (Products product : set) 
		{
		System.out.println(product.price + ", " + product.productName);	
		}

	}

}

 class Products implements Comparable<Products>
 {
	 int productId;
	 String productName;
	 int price;
	 
	 public Products(int productId, String productName, int price) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.price = price;
	 }

	 @Override
	 public int compareTo(Products p) 
	 {
		int result = Integer.compare(this.price,p.price);
		
		if(result == 0)
		{
			return this.productName.compareTo(p.productName);
		}
		return result;
	 }
	 
	 
 }
