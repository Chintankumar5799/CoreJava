package com.example.demo.constructor.Thread;

public class ThreadClass {
	public static void main(String[] args) {

//		Using Extend keyword
		ThreadExtend te=new ThreadExtend();
//		te.start();
		
//		try {
//			te.join();
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
		ThreadExtend te1=new ThreadExtend();
//		te1.start();

		
//		Using Implements method
		
		ThreadRunnable tr=new ThreadRunnable();
		Thread t=new Thread(tr);
		t.start();
		
		Thread t1=new Thread(tr);
		t1.start();
	}
}

// Thread.sleep method is for Context Switching

class ThreadExtend extends Thread{
	  public void run() 
	{
		 for(int i=0;i<5;i++) {
//			try {
//				Thread.sleep(1000);
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
			System.out.println(i);
		}
	}
}



class ThreadRunnable implements Runnable{


@Override
public void run() {
	 for(int i=0;i<4;i++) {
		 System.out.println(i);
		 try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	 }
	
}
}