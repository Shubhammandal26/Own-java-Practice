package com.kodewala.collections5;

import java.util.HashSet;

public class Driver1 {

	public static void main(String[] args) 
	{
		HashSet<Integer> number = new HashSet<Integer>();
		
		number.add(10);
		number.add(20);
		number.add(30);
		number.add(40);
		number.add(50);
		number.add(60);
		number.add(10);  // duplicate not allowed
		System.out.println(number);
		

	}

}
