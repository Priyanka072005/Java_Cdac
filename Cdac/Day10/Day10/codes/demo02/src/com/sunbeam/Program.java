package com.sunbeam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class Program {

	public static void main(String[] args) {
		List<Book> list = new ArrayList<Book>( ); 
		
		Collections.addAll(list,
		    new Book(4, "The Alchemist", "Novel", 493.23),
		    new Book(1, "The Archer", "Novel", 723.53),
		    new Book(5, "The Fountainhead", "Novel", 652.73),
		    new Book(2, "Atlas Shrugged", "Novel", 872.94),
		    new Book(6, "Harry Potter", "Novel", 423.68),
		    new Book(3, "Lord of Rings", "Novel", 621.53)	
		); 
		
		for(Book b : list) {
			System.out.println(b);
		}
		System.out.println();
		//random access -- get()
		int index = 3; 
		
		Book b = list.get(index); 
		System.out.println(b);
		
		System.out.println("FWD Traversing : ");
		Iterator<Book> trav = list.iterator(); 
		while(trav.hasNext()) {
			Book ele = trav.next(); 
			System.out.println(ele);
		}
		// searching -- find given element -- indexOf(), lastIndexOf(), contains(), remove(obj)
		//	to function these methods correctly, the element class (like Book) must have overridden equals() method
		//	and equals() should compare on desired fields (like id).
		System.out.println();
		int id = 5; 
		Book key = new Book(); 
		key.setId(id);
		
		int idx = list.indexOf(key); 
		
		if(idx!=-1) {
			Book bk = list.get(idx); 
			System.out.println(bk + " found at index " + idx);
		}
		else 
			System.out.println("not found");
		
		Collections.sort(list); //natural ordering 
		System.out.println("Sort on ID : ");
		for(Book bkk : list) {
			System.out.println(bkk);
		}
		
		class BookNameComparator implements Comparator<Book>{

			@Override
			public int compare(Book x, Book y) {
				int diff = x.getName().compareTo(y.getName());  
				return diff; 
			}
			
		}
		System.out.println("Name : ");
		Collections.sort(list, new BookNameComparator());
		for (Book book : list) {
			System.out.println(book);
		}
		
		System.out.println();
		
		class BookPriceComparator implements Comparator<Book>{

			@Override
			public int compare(Book x, Book y) {
				int diff = Double.compare(x.getPrice(), y.getPrice()); 
				return diff; 
			}
			
		}
		list.sort(new BookPriceComparator());
		System.out.println("Sorted on price : ");
		for (Book book : list) {
			System.out.println(book);
		}
		System.out.println();
		System.out.println("Max price book ");
		Book bk = Collections.max(list, new BookPriceComparator()); 
		System.out.println(bk);
	}

}
