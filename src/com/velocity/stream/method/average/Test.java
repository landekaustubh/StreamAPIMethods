package com.velocity.stream.method.average;

import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

import com.velocity.stream.method.allmatch.Employee;

public class Test {

	public static void main(String[] args) {

		List<Employee> list = new ArrayList<>();

		list.add(new Employee(1, "Akash", 2550.67));
		list.add(new Employee(2, "Nini", 4550.67));
		list.add(new Employee(3, "Savi", 3550.67));
		list.add(new Employee(4, "Sid", 6550.67));
		list.add(new Employee(5, "Ajay", 1550.67));

		DoubleSummaryStatistics dss = list.stream().collect(Collectors.summarizingDouble((e) -> e.getEmpsal()));
		
		System.out.println(dss);
		System.out.println(dss.getAverage());
	}

}
