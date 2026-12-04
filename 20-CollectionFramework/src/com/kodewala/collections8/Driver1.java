package com.kodewala.collections8;

import java.util.HashSet;
import java.util.Set;

public class Driver1 {

	public static void main(String[] args)
	{
		Student s1 = new Student("amit@gmail.com");
		Student s2 = new Student("rahul@gmail.com");
		Student s3 = new Student("amit@gmail.com");

        Set<Student> customers = new HashSet<>();

        customers.add(s1);
        customers.add(s2);
        customers.add(s3);

        System.out.println(customers.size());

	}

}
