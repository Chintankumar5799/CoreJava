package com.example.demo.constructor;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import com.sun.source.tree.CatchTree;

public class SerrializableInterface {
	public static void main(String[] args) {
		Person p=new Person("Chintan",5);
		
		
		try(FileOutputStream fos=new FileOutputStream("person.ser")){
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		
		oos.writeObject(p);
		System.out.println("Serializefileis Created.");
		}
		catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	
}
class Person implements Serializable{
	public static final long serialVersionUID=1L;
	
    private String name;
    private int id;
    
   public Person(String name, int id) {
	   this.name=name;
	   this.id=id;
   }
	
   public String toString() {
	   return id+" "+name;
   }
}