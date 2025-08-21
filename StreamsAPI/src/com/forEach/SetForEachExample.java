package com.forEach;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetForEachExample {

	public static void main(String[] args) {
		//fpr each methods using sets
		Set<Person> set1=new HashSet<Person>();
		set1.add(new Person("AA", 10));
		set1.add(new Person("BB", 20));
		set1.add(new Person("CC", 30));
		set1.add(new Person("DD", 40));
		set1.add(new Person("EE", 50));
		set1.add(new Person("FF", 60));
		
		//without using java 8 methods  
		System.out.println("--------------------------------------");
			for (Person p:set1) {
			System.out.println(p);
		}		
		System.out.println("--------------------------------------");

		//using consumer interface for each method
		set1.forEach((p)->{
			System.out.println(p);			
		});
		System.out.println("--------------------------------------");
	
		//using --Stream-- interface for each method
		System.out.println("--------------------------------------");
		set1.stream().forEach((p)->{
			System.out.println(p);						
		});
		System.out.println("--------------------------------------");
	}
}


class Person1{
	private String name;
	private int age;
	
	public Person1(String name, int age) { 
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
