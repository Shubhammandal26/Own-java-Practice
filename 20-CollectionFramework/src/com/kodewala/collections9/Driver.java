package com.kodewala.collections9;

import java.util.LinkedHashSet;

public class Driver {

	public static void main(String[] args) 
	{
		LinkedHashSet<String> set = new LinkedHashSet<String>();
		
		set.add("BLR");
		set.add("Chennai");
		set.add("Kolkata");
		set.add("Jaipur");
		set.add("Delhi");
		
		System.out.println(set);
		System.out.println(set.size());

	}

}
