package com.kodewala.collections15;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListExample {

	public static void main(String[] args) 
	{
		List<String> list = new ArrayList<String>();
		
		list.add("Kolkata");
		list.add("Mumbai");
		list.add("Delhi");
		list.add("Ahmedabad");
		list.add("Chennai");
		
//		for loop
		System.out.println("For Loop: ");
		
		for(int index = 0; index < list.size(); index++)
		{
			System.out.println(list.get(index));
		}
		
//		for each loop
		
		System.out.println("Using For Each: ");
		for(String product: list)
		{
			System.out.println(product);
		}
		
//		Using Iterator
		System.out.println("Using Iterator: ");
		
	  Iterator<String> itr = list.iterator();
	  while(itr.hasNext())
	  {
		  System.out.println(itr.next());
	  }

	}

}

