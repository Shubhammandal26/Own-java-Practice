package com.kodewala.collections10;

public class Product implements Comparable<Product>
{
	String productName;
	String productTypes;
	
	public Product(String productName, String productTypes) {
		super();
		this.productName = productName;
		this.productTypes = productTypes;
	}

	@Override
	public int compareTo(Product p)
	{
		int result = this.productName.compareTo(p.productName);
		if(result == 0)
		{
			return this.productTypes.compareTo(p.productTypes);
		}
		return this.productName.compareTo(p.productName);
	}
	
}
