package com.example.demo.constructor.collection;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ComparatorClass {
	 public static void main(String[] args) {
		 Map<Integer, Student> map = new HashMap<>();

	        map.put(1, new Student(3, "Zara"));
	        map.put(2, new Student(1, "Chintan"));
	        map.put(3, new Student(2, "Zara"));
	        map.put(4, new Student(4, "PQR"));
	        map.put(5, new Student(4, "PQR"));
	        
	        
	        List<Map.Entry<Integer,Student>> li=new ArrayList<>(map.entrySet());
	         li.sort(Comparator.comparing((Map.Entry<Integer,Student> e)->e.getValue().getName())
	        		 .thenComparing(e->e.getValue().getId()));
	         
	         System.out.println(li);
	}
}
