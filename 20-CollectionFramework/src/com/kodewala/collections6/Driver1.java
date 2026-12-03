package com.kodewala.collections6;

import java.util.HashSet;

public class Driver1 {

	public static void main(String[] args) 
	{
		HashSet<String> set = new HashSet<String>();
		
		set.add("Bengaluru");
		set.add("Hyderabad");
		set.add("Chennai");
		set.add("Kerala");
		set.add("Pune");
		
		System.out.println(set);
		System.out.println(set.contains("Chennai"));
		set.remove("Kerala");
		System.out.println("After Removing: " + set);

	}

}
