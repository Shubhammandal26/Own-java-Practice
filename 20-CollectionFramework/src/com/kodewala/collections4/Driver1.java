package com.kodewala.collections4;

import java.util.LinkedList;

public class Driver1 {

	public static void main(String[] args) 
	{
		LinkedList<String> patient = new LinkedList<String>();
		
		patient.add("Amit");
		patient.add("Aman");
		patient.add("Rahul");
		patient.add("Naina");
		patient.add("Kaushik");
		patient.add("Shubham");
		patient.addFirst("Ram");
		patient.removeLast();
		patient.add(2, "Ritesh");
		System.out.println(patient.get(3));
		
		
		System.out.println(patient);

	}

}
