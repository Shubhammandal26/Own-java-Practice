package com.kodewala.collections13;

import java.util.HashMap;

public class HashMapExamplie1 {

	public static void main(String[] args) 
	{
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		
		map.put("KA", 1);
		map.put("TS", 2);
		map.put("KL", 3);
		map.put("AP", 4);
		map.put("TN", 5);
		map.put("JHK", 6);
		
		System.out.println(map.get("KL")); // 3
		System.out.println(map.size()); // 6
		System.out.println(map.containsKey("KA")); // true
		System.out.println(map.remove("JHK", 6)); // true
		System.out.println(map.size()); // After removing JHK size -> 5
		System.out.println(map.containsValue(2)); // true
		

	}

}
