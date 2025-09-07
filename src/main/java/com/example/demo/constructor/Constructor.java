package com.example.demo.constructor;

public class Constructor {
	public static void main(String[] args) {
		ConstParent cp=new ConstParent(5,"Chintan");
		ConstParent conp=new ConstParent(cp);
		
		conp.x=14;
		System.out.println(conp.x+" "+conp.name);
		System.out.println(cp.x+" "+cp.name);
		
		
//		Using clone
		ConstParent conpClone=new ConstParent(conp);
		try {
			conpClone.clone();
			System.out.println(conpClone.x+" "+conpClone.name);
			conpClone.x=8;
			System.out.println(conpClone.x+" "+conpClone.name);
			
		} catch (CloneNotSupportedException e) {
			e.printStackTrace();
		}
		
		
	}
}

class ConstParent implements Cloneable{
	int x;
	final String name;
	public ConstParent(int x, String name){
		this.x=x;
		this.name=name;
	}
	
	public ConstParent(ConstParent conParent) {
		this.x=conParent.x;
		this.name=conParent.name;
	}
	
	
	@Override
	
	public ConstParent clone() throws CloneNotSupportedException {
		return (ConstParent) super.clone();
	}
}