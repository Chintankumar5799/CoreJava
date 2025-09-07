package com.example.demo.constructor.collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapClass {
	public static void main(String[] args) {
		HashMap<Integer, String> hm=new HashMap<>();
		hm.put(3, "CBN");
		hm.put(1, "XYZ");
		hm.put(8, "PQR");
		System.out.println(hm.keySet());
		
		
		//While loop
		Set s=hm.entrySet();
		Iterator it=s.iterator();
		while(it.hasNext()) {
			Map.Entry e=(Map.Entry) it.next();
			System.out.println(e.getKey()+" "+e.getValue());
		}
		
		//For loop
		for(Map.Entry e:hm.entrySet()) {
			System.out.println(e.getKey()+" "+e.getValue());
		}
		
	}
}
