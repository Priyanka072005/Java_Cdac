package com.sunbeam;

 
//class Person{
//	//TODO 
//}
//class Employee extends Person{
//	//TODO 
//}
//class Manager extends Employee{
//	
//}
//public class Program {
//	public static void main(String[] args) {
//		/* 
//		Person p = new Person(); 
//		boolean flag = p instanceof Person; 
//		
//		System.out.println(flag);
//		*/ 
//		
//		/* 
//		Person p = new Employee();  
//		boolean flag = p instanceof Person; 
//		
//		System.out.println(flag);
//		
//		*/ 
//		/* 
//		Person p = new Manager();   
//		boolean flag = p instanceof Person; 
//		
//		System.out.println(flag);
//		
//		*/ 
//		/* 
//		Person p = new Employee();    
//		boolean flag = p instanceof Person; 
//		
//		System.out.println(flag);
//		
//		*/
//		/* 
//		Person p = new Person();    
//		boolean flag = p instanceof Employee; 
//		
//		System.out.println(flag);
//		*/ 
//		Person p = new Employee();     
//		boolean flag = p instanceof Manager; 
//		
//		System.out.println(flag);
//	}
//}

class SuperClass {
	public void fun1() {
		System.out.println("SuperClass.fun1()");
	}
}

class SubClass extends SuperClass {
	@Override
	public void fun1() {
		System.out.println("SubClass.fun1()");
	}

	public void fun2() {
		System.out.println("SubClass.fun2()");
	}
}

public class Program {
	public static void main(String[] args) {
		// SuperClass obj1 = new SuperClass();
		// obj1.fun1();

		/*
		 * SubClass obj2 = new SubClass(); obj2.fun2();
		 */

		/*
		 * SubClass obj3 = new SubClass(); obj3.fun1();
		 */
		
		SuperClass obj4 = new SubClass(); // upcasting 
		obj4.fun1();
		//obj4.fun2( ); // NOT OK 
		
		SubClass obj5 = (SubClass) obj4; // downcasting 
		obj5.fun2(); 
	}
}
