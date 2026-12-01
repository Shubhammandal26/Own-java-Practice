package com.kodewala.collections5;

import java.util.HashSet;

public class Driver {

	public static void main(String[] args)
	{
//		HashSet do not allow duplicate element
//		Default capacity 16(0 -> 15)
		
	  HashSet<String> set = new HashSet<String>();
	  
	  set.add("Jamshedpur");
	  set.add("Kolkata");
	  set.add("Nagpur");
	  set.add("Pune");
	  
	  System.out.println(set);

	}

}
