package com.sunbeam;

import java.util.Collections;
import java.util.NavigableSet;
import java.util.TreeSet;

public class Program {

	public static void main(String[] args) {
		TreeSet<String> set = new TreeSet<String>( ); 
		Collections.addAll(set,"A","B","C","D","E","F","G","H","I","J"); 
		
		System.out.println("ele : "+set);
		System.out.println("First : "+set.first());
		System.out.println("Last : "+set.last());
		
		System.out.println("HeadSet : "+set.headSet("E")); //HeadSet : [A, B, C, D]
		
		System.out.println("TailSet : "+set.tailSet("F")); //[F, G, H, I, J]
		
		System.out.println("Higher : "+set.higher("A"));// B
		System.out.println("Higher : "+set.lower("G"));// F
		
		NavigableSet<String> descSet = set.descendingSet(); 
		System.out.print("Desc Set : ");
		for(String ele  : descSet) {
			System.out.print(ele + " ");
		}
		

	}

}
