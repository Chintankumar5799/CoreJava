package com.example.demo.constructor;

public class InheritConstructor {
	public static void main(String[] args) {
		Child c=new Child(5);
	}
	
	
}

class Child extends Parent{
	int x=5;
	public Child(){
	
		System.out.println("Child Class");
	}
	public Child(int x) {
		this();
		System.out.println("Child class Parameterise");
		this.x=x;
	}
}
class Parent{
	public Parent()
	{
		System.out.println("Parent Class");
	}
}