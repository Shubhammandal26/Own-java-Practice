package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class FlatMapExample4 {

	public static void main(String[] args) 
	{
		List<List<List<String>>> orders = Arrays.asList(Arrays.asList(Arrays.asList("Laptop", "Mouse"),
				Arrays.asList("Keyboard")),
				Arrays.asList(Arrays.asList("Mobile", "Charger"),
						Arrays.asList("Headphones")));
		
		orders.stream().flatMap(order -> order.stream()).flatMap(product -> product.stream())
		.forEach(o -> System.out.println(o));

	}

}
