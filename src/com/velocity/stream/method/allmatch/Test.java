package com.velocity.stream.method.allmatch;

import java.util.ArrayList;
import java.util.List;

public class Test {

	public static void main(String[] args) {
		
		List<Employee> list = new ArrayList<>();
		
//		list.add(new Employee(1, "Akash", 2550.67));
//		list.add(new Employee(2, "Nini", 4550.67));
//		list.add(new Employee(3, "Savi", 3550.67));
//		list.add(new Employee(4, "Sid", 6550.67));
//		list.add(new Employee(5, "Ajay", 1550.67));

		// It is giving false because the all names not start with "A".
	    
		//System.out.println(list.stream().allMatch(e -> e.getEmpName().contains("A")));
	
	    list.add(new Employee(1, "Akash", 2550.67));
		list.add(new Employee(2, "Akshay", 4550.67));
		list.add(new Employee(3, "Aarya", 3550.67));
		list.add(new Employee(4, "Anagha", 6550.67));
		list.add(new Employee(5, "Ajay", 1550.67));
		
		// It is giving True because the all names start with "A".
		
		System.out.println(list.stream().allMatch(e -> e.getEmpName().contains("A")));
	}

}
