package com.kodewala.collections15;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver2 {

	public static void main(String[] args) 
	{
		List<String> list = new ArrayList<String>();
		
		list.add("Delhi");
		list.add("Bengaluru");
		list.add("Ahmedabad");
		list.add("Gurugram");
		
		Iterator<String> itr = list.iterator();
		
		while(itr.hasNext())
		{
//			list.remove(2);
			list.set(1, "Chennai");
			System.out.println(itr.next());
		}

	}

}
