package com.kodewala.collections15;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Driver4 {

	public static void main(String[] args) 
	{
		List<Integer> number = new ArrayList<Integer>();
		
		number.add(50);
		number.add(10);
		number.add(40);
		number.add(30);
		number.add(20);
		
//		Sort Element
		Collections.sort(number);
		System.out.println("Sort: " + number);
		
//		Reverse Element
		Collections.reverse(number);
		System.out.println("Reverse: " + number);
		
//		Find Maximum
		System.out.println("Maximum: " + Collections.max(number));
		
//		Find Minimum
		System.out.println("Minimum: " + Collections.min(number));
		
		Collections.shuffle(number);
		System.out.println("Shuffle: " + number);
		
		System.out.println("Frequency: " + Collections.frequency(number, 20));

	}

}
