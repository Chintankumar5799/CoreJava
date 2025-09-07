package com.example.demo.constructor.collection;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class queueClass {
	public static void main(String[] args) {
		Queue<String> qu=new LinkedList<>();
		qu.add("ABC");
		qu.add("XYZ");
		qu.add("PQR");
		qu.add("LMN");
		
		for (String s : qu) {
			System.out.println(s);
		}
		
		PriorityQueue<String> pq=new PriorityQueue<>(qu);
		pq.add("OBJ");
		
		System.out.println(pq.poll());
		System.out.println(pq);
	}

}
