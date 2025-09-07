package com.example.demo.constructor;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ImmutableClass {
	public static void main(String[] args) {
		List<Integer> list=new ArrayList<>(Arrays.asList(1,2,3));
		Main ic=new Main("Chintan", list);
		
		list.add(8);
		
		System.out.println(ic.getValue());
		
	}
}

final class Main{
	final private List<Integer> intValue;
	final private String name;
	
	public Main(String name, List<Integer> intValue) {
		this.intValue=Collections.unmodifiableList(new ArrayList<>(intValue));
		this.name = "";
		
	}
	
	public List<Integer> getValue() {
		return intValue;
	}
	
	public String getName() {
		return name;
	}
	
}
