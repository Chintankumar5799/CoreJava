package com.example.demo.constructor.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListClass {
public static void main(String[] args) {
	ArrayList<Integer> list=new ArrayList<>(Arrays.asList(1,3,5,6));
	list.add(8);
	
	list.remove(Integer.valueOf(3));
	list.forEach(x->{
		System.out.print(x+" ");
	});
	
	//Iterator 
	System.out.println("Iterator ---------------");
	Iterator it=list.iterator();
	while(it.hasNext()) {
		System.out.println(it.next());
	}
	
	//List Iterator
	System.out.println("List Iterator------------");
	ListIterator<Integer> li=list.listIterator(list.size() );
	while(li.hasPrevious()) {
		System.out.println(li.previous());
	}
	
	
//	List->to array
	System.out.println("List->to array------------");
	Integer[] arrayInt=list.toArray(new Integer[0]);
	for(int i:arrayInt) {
		System.out.println(i);
	}
}
}

