package com.kodewala.collections7;

public class Driver {

	public static void main(String[] args) 
	{
		String s1 = "Kodewala";
		String s2 = "Kodewala Academy";
		
		System.out.println(s1.equals(s2));  // false
		System.out.println(s1.hashCode() + " ," + s2.hashCode());

	}

}
