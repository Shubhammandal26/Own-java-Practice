package com.kodewala.collections15;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapExample1 {

	public static void main(String[] args) 
	{
		HashMap<String, String> map = new HashMap<String, String>();
		
		map.put("GJ", "AHM");
		map.put("TN", "CH");
		map.put("KA", "BLR");
		map.put("OD", "BBSR");
		map.put("JHK", "JSR");
		
		Set<Entry<String, String>> product = map.entrySet();
		
	 Iterator<Entry<String, String>> itr = product.iterator();
	 
	 while(itr.hasNext())
	 {
		 Entry<String, String> pro  = itr.next();
		 System.out.println(pro.getKey() + ", " + pro.getValue());
	 }
	}

}
