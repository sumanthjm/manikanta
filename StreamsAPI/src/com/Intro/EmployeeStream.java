package com.Intro;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EmployeeStream {

	public static void main(String[] args) {
		List<Employee> l1=getEmps();
		//-------------------------sorted by name-------------------------------------
//		l1.stream().sorted(new Comparator<Employee>() 
//		{
//			@Override
//			public int compare(Employee o1, Employee o2) 
//			{
//				return o1.getName().compareTo(o2.getName());
//			} b 
//		}).forEach(System.out::println);
		//--------------------------------------------------------------
		
		//-------------------------sorted by age-------------------------------------
//		l1.stream().sorted((o1, o2) -> Integer.compare(o1.getAge(), o2.getAge())).forEach(System.out::println);
		l1.stream().sorted((o1, o2) -> Integer.compare(o2.getAge(), o1.getAge())).forEach(System.out::println);
		//--------------------------------------------------------------
	}
	private static List<Employee> getEmps(){
		List<Employee> lis=new ArrayList<Employee>();
		lis.add(new Employee(1, "aumi1", "sumhji@gmaail.com", 29));
		lis.add(new Employee(2, "xum2", "sumtri@gmaail.com", 30));
		lis.add(new Employee(3, "cumi3", "sumi@gmaail.com", 23));
		return lis;
	}
}


class Employee{
	private int id;
	private String name;
	private String email;
	private int age;
	
	
	//cons
	public Employee(int id, String name, String email, int age) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.age = age;
	}
	//gg and ss
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", email=" + email + ", age=" + age + "]";
	}
	
	
	
}