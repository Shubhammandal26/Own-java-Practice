package com.kodewala.collections15;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class Driver3 {

	public static void main(String[] args)
	{
		CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<String>();
		
		list.add("Delhi");
		list.add("Bengalore");
		list.add("Ahmedabad");
		list.add("Kolkata");
		
		Iterator<String> itr = list.iterator();
		list.add("Mumbai");
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		System.out.println(list);

	}

}
