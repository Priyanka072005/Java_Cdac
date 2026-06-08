package com.sunbeam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Vector;

public class Program {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		//LinkedList<Integer> list = new LinkedList<Integer>( );
		//Vector<Integer> list = new Vector<Integer>( );

		Collections.addAll(list, 11, 22, 33, 44, 55);

		// for-each loop (Since Java 1.2) ( works for all Collections)

		for (Integer i : list) {
			System.out.println(i);
		}
		
		System.out.println();
		// Using Iterator (Since Java 1.2) ( works for all Collections)
		System.out.println("FWD : ");
		Iterator<Integer> trav = list.iterator(); 
		while(trav.hasNext()) {
			Integer ele = trav.next(); 
			System.out.println(ele);
		}
		System.out.println();
		//For loop
		System.out.println("for loop : ");
		for(int i = 0 ; i < list.size() ; i++) {
			Integer ele = list.get(i); 
			System.out.println(ele);
		}
		System.out.println();
		
		
	}

}
