package com.kodewala.collections10;

public class Products implements Comparable<Products>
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
	public int compareTo(Products o) 
	{
		return this.productName.compareTo(o.productName);
	}
	
	

}
