package com.example.demo.constructor;

public class isaAndHasaRealtion {
	public static void main(String[] args) {
		Composition c=new Composition();
		
		AggregationParent ap=new AggregationParent();
		Aggregation a=new Aggregation(ap);
		c.show();
		a.visible();
		
//		to prove aggregation is weak relation then comment aggregation part then 
//		you can call visible method directly by aggregation Parent class;
//		ap.visible;
	}
	
}

class Composition{
	CompositionParent cp;
	public Composition() {
		 cp=new CompositionParent();
	}
	
	public void show() {
		cp.show();
	}
}
 class CompositionParent{
	 public void show() {
		 System.out.println("Composition Parent...");
	 }
}
class Aggregation{
	AggregationParent ap;
	public Aggregation(AggregationParent ap){
		this.ap=ap;
	}
	
	public void visible() {
		ap.visible();
	}
}

class AggregationParent{

	public void visible() {
		System.out.println("Aggregation Parent....");
		
	}
	
}