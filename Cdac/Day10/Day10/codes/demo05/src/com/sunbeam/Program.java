package com.sunbeam;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class Program {

	public static void main1(String[] args) {
		Queue<String> q = new ArrayDeque<String>(); // LinkedList();
		//Queue<String> q = new LinkedList<String>(); 
		q.offer("one"); 
		q.offer("two"); 
		q.offer("Three");
		q.offer("Four"); 
		
		System.out.println("First ele : "+ q.peek());
		while(!q.isEmpty()) {
			String ele = q.poll(); 
			System.out.println(ele);
		}
		System.out.println("Removing ele from empty queue : "+q.poll());

	}
	public static void main(String[] args) {
		Queue<String> q = new ArrayDeque<String>(); // LinkedList();
		//Queue<String> q = new LinkedList<String>(); 
		q.add("one");
		q.add("two");
		q.add("three");
		q.add("four");
		System.out.println("First ele : " + q.peek());
		
		while(!q.isEmpty()) {
			String ele = q.remove(); 
			System.out.println(ele);
		}
		System.out.println("Removing ele from empty queue : "+q.remove());
	}

}
