package com.example.demo.constructor.collection;

import java.util.LinkedHashSet;
import java.util.TreeSet;

public class LinkedAndTreeSet {
	public static void main(String[] args) {
		LinkedHashSet<String> ls=new LinkedHashSet<>(2);
		ls.add("A");
		ls.add("C");
		ls.add("B");
		
		ls.forEach(x->{
			System.out.println(x);
		});
		
		System.out.println(ls.contains("B"));
		System.out.println(ls.size());
		
		
		//Tree Set
		TreeSet<String> ts=new TreeSet<>(ls);
		
		ts.forEach(x->{
			System.out.println(x);
		});
		
		TreeSet<String> tsd=(TreeSet<String>) ts.descendingSet();
		tsd.forEach(x->{
			System.out.println(x);
		});
		
		System.out.println(ts.tailSet("B",true));
		
	}

}
