package com.sunbeam;

import java.util.ArrayDeque;
import java.util.Deque;

public class Program {

	public static void main1(String[] args) {
		//Dequeue as stack 
		Deque<Integer> q = new ArrayDeque<Integer>( ); //Dequeue as a stack 
		q.offerFirst(10); 
		q.offerFirst(20);
		q.offerFirst(30);
		q.offerFirst(40);
		
		while(!q.isEmpty()) {
			Integer ele = q.pollFirst(); 
			System.out.println(ele);
		}
		

	}
	public static void main(String[] args) {
		Deque<Integer> q = new ArrayDeque<Integer>( ); //Dequeue as a queue
		q.offerLast(10);
		q.offerLast(20);
		q.offerLast(30);
		q.offerLast(40);
		while(!q.isEmpty()) {
			Integer ele = q.pollFirst(); 
			System.out.println(ele);
		}
	}

}
