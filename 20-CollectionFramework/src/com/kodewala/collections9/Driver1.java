package com.kodewala.collections9;

import java.util.LinkedHashSet;

public class Driver1 {

	public static void main(String[] args)
	{
		LinkedHashSet<String> cities = new LinkedHashSet<String>();
		
		cities.add("Bhubaneswar");
		cities.add("Delhi");
		cities.add("Mumbai");
		cities.add("Bangalore");
		cities.add("Delhi");

		System.out.println(cities);
	}
  }
