package com.sunbeam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class Program {

	public static void main(String[] args) {
		List<String> list = new ArrayList<String>(); 
		list.add("India"); 
		list.add("USA");
		list.add("Iran");
		list.add("Iraq");
		list.add("India");
		list.add("Germany");
		list.add("Denmark"); 
		
		//add() , add(index) , get() , set() , remove() 
		System.out.println("Size : "+list.size());
		
		System.out.println("ele : "+list);
		
		int index = 3; 
		list.add(index, "Finland");
		System.out.println("ele : "+list);
		
		String e5 = list.get(index); 
		System.out.println("ele : "+e5);
		
		e5 = e5.toUpperCase(); 
		
		list.set(index, e5); 
		
		System.out.println("ele : "+list);
		
		list.remove(index); 
		System.out.println("ele : "+list);
		
		//contains() -- searching 
		String find = "USA"; 
		
		boolean found = list.contains(find); 
		if(found)
			System.out.println(find  + " found ");
		else 
			System.out.println("Not found");
		
		//indexOf() , lastIndexOf() ---(find the element and access it )
		
		int idx = list.indexOf(find); 
		
		if(idx!=-1) {
			System.out.println(find + " found at index " + idx);
		}
		else 
			System.out.println("Element not found");
		
		idx = list.lastIndexOf(find); 
		
		if(idx!=-1) {
			System.out.println(find + " found at index " + idx);
		}
		else 
			System.out.println("Element not found");
		
		System.out.print("FWD traversing : ");
		Iterator<String> trav = list.iterator(); 
		while(trav.hasNext()) {
			String ele = trav.next(); 
			System.out.print(ele + " ");
		}
		list.clear(); 
		System.out.println();
		//helper-class 
		Collections.addAll(list,"Rohan","Ketan","Amit","Pratik","Nilesh"); 
		System.out.println(list);
		
		Collections.sort(list); // natural ordering 
		
		System.out.println(list);
		
		Collections.shuffle(list);
		
		System.out.println(list);
		
		class StringComparator implements Comparator<String>{

			@Override
			public int compare(String x, String y) {
				int diff = -x.compareTo(y); 
				return diff; 
			}
			
		}
		Collections.sort(list,new StringComparator());
		
		System.out.println(list);
	}

}



