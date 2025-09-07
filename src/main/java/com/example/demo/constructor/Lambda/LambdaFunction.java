package com.example.demo.constructor.Lambda;

public class LambdaFunction {
	public static void main(String[] args) {
		
		//If i not write just l1 thne it gives hashcode kind of thing. So, method name is necessary.
		// Supplier
		  lSupplier l1=()->{
			return  "Hello";
		  };
		  System.out.println(l1.greeting());
		  
		  
		  //Consumer
		  lConsumer l2=(name)->{
			  System.out.println("Hello...."+name);
		  };
		  l2.hello("Chintan");
		  
		  //Predicate
		  lPredicate l3=(a)->{
			  return  (a>10)?true:false;
		  };
		  System.out.println(l3.isTrue(6));
		  
		  //Function
		  lFunction l4=(x,y)->{
			  return x+y;
		  };
		  System.out.println(l4.sum(3,4));
		  //static method in interface
		  System.out.println(lFunction.multi(3, 4));
		  
		  
	}
     

}

@FunctionalInterface
interface lSupplier{
	public String greeting();
}

interface lConsumer{
	public void hello(String name);
	
}

interface lPredicate{
	public boolean isTrue(int a);
}

interface lFunction{
	public int sum(int x, int y);
	static public int multi(int x, int y) {
		return x*y;
	}
	
}