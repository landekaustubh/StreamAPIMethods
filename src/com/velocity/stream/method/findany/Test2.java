package com.velocity.stream.method.findany;

import java.util.OptionalInt;
import java.util.stream.IntStream;

public class Test2 {

	public static void main(String[] args) {
		
	IntStream i1 = IntStream.of(4,8,5,12,16,20).parallel();

	i1 = i1.filter(i -> i%4==0);
	
	OptionalInt o1 = i1.findAny();
	
	if (o1.isPresent()) { 
		System.out.println(o1.getAsInt()); 
		} 
	}

}
