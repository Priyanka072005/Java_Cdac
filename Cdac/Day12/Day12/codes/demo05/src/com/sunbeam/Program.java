package com.sunbeam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Program {

	public static void main1(String[] args) {
		Integer[] arr = {1,2,3,4,5,6,7,8,9,10}; 
		
		Stream<Integer> strm = Arrays.stream(arr); 
		
		strm
		.forEach(e -> System.out.println(e));
	}
	public static void main2(String[] args) {
		List<String> list = new ArrayList<String>(); 
		list.add("Sunbeam karad"); 
		list.add("Sunbeam Pune");
		list.add("Sunbeam"); 
		
		Stream<String> strm = list.stream(); 
		
		strm
		.map(word -> word.toUpperCase())
		.forEach(e -> System.out.println(e));
	}
	public static void main3(String[] args) {
		String[] names = {"Smita", "Rahul", "Rachana", "Amit", "Shraddha", "Nilesh", "Rohan", "Pradnya", "Rohan", "Pooja", "Lalita"};
		Stream<String> strm = Stream.of(names); 
		
		strm
		.forEach(e -> System.out.println(e));
	}
	public static void main4(String[] args) {
		String[] names = {"Smita", "Rahul", "Rachana", "Amit", "Shraddha", "Nilesh", "Rohan", "Pradnya", "Rohan", "Pooja", "Lalita"};
		Stream<String> strm = Stream.of(names); 
		
		strm
		.filter(word -> word.endsWith("a"))
		.forEach(e -> System.out.println(e));
		
	}
	public static void main5(String[] args) {
		String[] names = {"Smita", "Rahul", "Rachana", "Amit", "Shraddha", "Nilesh", "Rohan", "Pradnya", "Rohan", "Pooja", "Lalita"};
		Stream<String> strm = Stream.of(names); 
		
		strm
		.sorted((x,y) -> x.compareTo(y))
		.forEach(e -> System.out.println(e));
	}
	public static void main6(String[] args) {
		String[] names = {"Smita", "Rahul", "Rachana", "Amit", "Shraddha", "Nilesh", "Rohan", "Pradnya", "Rohan", "Pooja", "Lalita"};
		Stream<String> strm = Stream.of(names);
		
		strm
		.skip(2)
		.limit(4)
		.forEach(e -> System.out.println(e));
	}
	public static void main7(String[] args) {
		String[] names = {"Smita", "Smita", "Rachana", "Amit", "Shraddha", "Nilesh", "Rohan", "Pradnya", "Rohan", "Pooja", "Lalita"};
		Stream<String> strm = Stream.of(names);
		
		strm
		.distinct()
		.forEach(e -> System.out.println(e));
	}
	public static void main(String[] args) {
		String[] names = {"Smita", "Smita", "Rachana", "Amit", "Shraddha", "Nilesh", "Rohan", "Pradnya", "Rohan", "Pooja", "Lalita"};
		Stream<String> strm = Stream.of(names);
		
		long cnt = strm
		.count(); 
		
		System.out.println("cnt : "+ cnt);
	}

}



