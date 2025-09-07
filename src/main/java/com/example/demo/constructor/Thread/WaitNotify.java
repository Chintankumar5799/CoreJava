package com.example.demo.constructor.Thread;

public class WaitNotify {
	
	public static void main(String[] args) {
		Object lock =new Object();
		
		Thread t1=new Thread(new TA(lock));
		Thread t2=new Thread(new TB (lock));
		
		t1.start();
		t2.start();
		
	}
   
}

class TA implements Runnable{
	private final Object lock;
	
	public TA(Object lock){
		this.lock=lock;
	}
	
	@Override
	public void run() {
		
	synchronized (lock) {
		for(int i=0;i<3;i++) {
			System.out.println("A");
			lock.notify();
			                                 
			try {
				System.out.println("--------A-------");
				lock.wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
		}
	}
		
	}

}


class TB implements Runnable{
	private final Object lock;
	
	public TB(Object lock){
		this.lock=lock;
	}
	
	@Override
	public void run() {
		
		synchronized(lock){
		for(int i=0;i<3;i++) {
			System.out.println("B");
			lock.notify();
			
			try {
				System.out.println("--------B-------");
				lock.wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
		}
		}
		
	}

}
