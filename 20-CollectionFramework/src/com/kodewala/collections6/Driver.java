package com.kodewala.collections6;

import java.util.HashSet;

public class Driver {

	public static void main(String[] args) 
	{
		HashSet<String> set = new HashSet<String>();
		
		set.add("BLR");
		set.add("Chennai");
		set.add("Kolkata");
		set.add("Pune");
		set.add("Hyderabad");
		set.add(null);
		
		System.out.println(set);

	}

}
