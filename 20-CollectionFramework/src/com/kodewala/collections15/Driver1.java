package com.kodewala.collections15;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Driver1 {

	public static void main(String[] args) 
	{
		List<String> list = new ArrayList<String>();
		list.add("Delhi");
		list.add("Bengalore");
		
		
		List<String> list1 = Arrays.asList("BLR", "Delhi", "AHM"); // fixed in size 
		list1.set(1, "Mysore");
		System.out.println(list1);
		
		List<String> unmodifiableList = Collections.unmodifiableList(list);
		unmodifiableList.set(1, "Nothing");

	}

}
