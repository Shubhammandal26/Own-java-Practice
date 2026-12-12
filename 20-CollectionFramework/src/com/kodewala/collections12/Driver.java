package com.kodewala.collections12;

import java.util.HashMap;
import java.util.Map;

public class Driver {

	public static void main(String[] args) 
	{
		HashMap<String, String> map = new HashMap<String, String>();
		
//		Default Capacity = 16
//		Storing key(will be unique) and value(can be duplicate)
		
		map.put("Karnatka", "Bangalore");
		map.put("Tamil Nadu", "Chennai");
		map.put("Andra Pradesh", "VishakaPatnam");
		map.put("Gujrat", "GandhiNagar");
		map.put("Telangana", "Hyderabad");
		map.put("West Bengal", "Kolkata");
		
		for(Map.Entry<String, String> entry: map.entrySet())
		{
			System.out.println("State " + entry.getKey() + ", Capital: " + entry.getValue());
		}
		
		System.out.println(map.get("Karnatka"));

	}

}
