package com.forEach;

import java.util.ArrayList;
import java.util.List;

public class ForEachMethods {

	public static void main(String[] args) {
		
		List<Person> l1=new ArrayList<Person>();
		l1.add(new Person("AA", 10));
		l1.add(new Person("BB", 20));
		l1.add(new Person("CC", 30));
		l1.add(new Person("DD", 40));
		l1.add(new Person("EE", 50));
		l1.add(new Person("FF", 60));
		
		//without using java 8 methods  
//		System.out.println("--------------------------------------");
//		for (Person p:l1) {
//			System.out.println(p);
//		}
		System.out.println("--------------------------------------");
		
		//using consumer interface for each method
//		l1.forEach((p)->{
////			System.out.print(p.getName()+" : ");			
////			System.out.println(p.getAge());			
//			System.out.println(p);			
//		});
//		System.out.println("--------------------------------------");
//		
//		//using --Stream-- interface for each method
		System.out.println("--------------------------------------");
		l1.stream().forEach((p)->{
			System.out.println(p);						
		});
//		System.out.println("--------------------------------------");
	}
}


class Person{
	private String name;
	private int age;
	
	public Person(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	//ss gg
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + "]";
	}
}















































