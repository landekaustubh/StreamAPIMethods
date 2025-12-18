package com.velocity.stream.method.anymatch;

import java.util.ArrayList;
import java.util.List;

import com.velocity.stream.method.allmatch.Employee;

public class Test {

	public static void main(String[] args) {
		
		List<Employee> list = new ArrayList<>();

		list.add(new Employee(1, "Akash", 2550.67));
		list.add(new Employee(2, "Nini", 4550.67));
		list.add(new Employee(3, "Savi", 3550.67));
		list.add(new Employee(4, "Sid", 6550.67));
		list.add(new Employee(5, "Ajay", 1550.67));
		
		System.out.println(list.stream().anyMatch(e -> e.getEmpName().contains("A"))); 

	}

}
