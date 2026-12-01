package com.kodewala.collections4;

import java.util.LinkedList;

public class LinkedListExample {

	public static void main(String[] args) 
	{
		LinkedList<String> product = new LinkedList<String>();
		
		product.add("Laptop");
		product.add("Smartphone");
		product.add("Tablet");
		product.add("SmartWatch");
		
	  System.out.println("Electronic Product: " + product);
	  
	  product.addFirst("TV");
	  product.addLast("Camera");
	  
	  product.remove("Tablet");
      
	  System.out.println("Updated Products: " + product);
	}

}
