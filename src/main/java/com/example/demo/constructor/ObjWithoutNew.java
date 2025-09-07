package com.example.demo.constructor;

import java.lang.reflect.InvocationTargetException;

public class ObjWithoutNew {
	public static void main(String[] args) {

		try {

			java.lang.reflect.Constructor<MyClass> con = MyClass.class.getDeclaredConstructor();
			MyClass mc = con.newInstance();
			System.out.println(mc.x);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

class MyClass {
	public int x = 5;
}