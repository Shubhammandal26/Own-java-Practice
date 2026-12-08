package com.kodewala.collections10;

import java.util.TreeSet;

public class Driver2 {

	public static void main(String[] args)
	{
		Products pro1 = new Products(101, "Laptop", 65000);
		Products pro2 = new Products(101, "Mobile", 25000);
		Products pro3 = new Products(101, "Laptop", 45000);
		Products pro4 = new Products(101, "Laptop", 35000);
		Products pro5 = new Products(101, "WashingMachine", 9500);
		Products pro6 = new Products(101, "WashingMachine", 9500);
		
		TreeSet<Products> ps = new TreeSet<Products>();
		
		ps.add(pro1);
		ps.add(pro2);
		ps.add(pro3);
		ps.add(pro4);
		ps.add(pro5);
		ps.add(pro6);
		
		for(Products p: ps)
		{
			System.out.println(p.productName);
		}
		
	}

}
