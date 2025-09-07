package com.example.demo.constructor.collection;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class comparableClass {
	public static void main(String[] args) {
		Map<Integer, Student> hmap=new HashMap<>();
		hmap.put(2,new Student(4, "John"));
		hmap.put(1,new Student(1, "Martin"));
		hmap.put(3,new Student(3, "Tom"));
		hmap.put(4,new Student(8, "Akash"));
		
		List<Map.Entry<Integer, Student>> hmapList=new ArrayList<>(hmap.entrySet());
		hmapList.sort(Comparator.comparing(e->e.getValue().getName()));
		
		System.out.println(hmapList);
	}
}


class StudentClass implements Comparable<Student>{
	int id;
	String name;
	public StudentClass(int id, String name) {
		this.id=id;
		this.name=name;
	}
	
	public String toString() {
		return id+" "+name;
	}
	
	public String getName() {
		return name;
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

	@Override
	public int compareTo(Student o) {
		return name.compareTo(o.name);
	}
}