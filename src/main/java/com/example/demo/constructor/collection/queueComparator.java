package com.example.demo.constructor.collection;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;

public class queueComparator {
	public static void main(String[] args) {
		
//		Comparator<Student> c=(s1,s2)->Integer.compare(s1.id,s2.id);
		Comparator<Student> c=(s1,s2)->s1.getName().compareTo(s2.getName());
		
		PriorityQueue<Student> pq=new PriorityQueue<>(c);
		pq.add(new Student(1,"Chintan"));
		pq.add(new Student(8,"ABC"));
		pq.add(new Student(3,"PQR"));
		pq.add(new Student(10,"Roshani"));
		pq.add(new Student(3,"PQR"));
		
		System.out.println(pq);
	    while(!pq.isEmpty()) {
	    	System.out.println(pq.poll());
	    }
		
	}

}

class Student{
	int id;
	String name;
	public Student(int id, String name) {
		this.id=id;
		this.name=name;
	}
	
	public String toString() {
		return id+" "+name;
	}
	
	public String getName() {
		return name;
	}
	
	public int getId() {
		return id;
	}
	
	public boolean equals(Object obj) {
		if(this==obj)return true;
		if(obj==null || getClass()!=obj.getClass()) return false;
		
		Student stu=(Student) obj;
		return id==stu.id && name.equals(stu.name);
	}
	
	public int hashCode() {
		return Objects.hash(id,name);
	}
}