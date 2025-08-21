package com.Intro;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

public class StreamApiMap {

	public static void main(String[] args) {
		List<EmployeesDetails> emps=new ArrayList<EmployeesDetails>();
		emps.add(new EmployeesDetails(1, "AAA", "A@gmail.com", "A1234"));
		emps.add(new EmployeesDetails(2, "BBB", "B@gmail.com", "B1234"));
		emps.add(new EmployeesDetails(3, "CCC", "C@gmail.com", "C1234"));
 
		List<EmployeesDTO> empDto=new ArrayList<EmployeesDTO>(); 
		for(EmployeesDetails e1:emps) {
			empDto.add(new EmployeesDTO(e1.getId(), e1.getName(), e1.getEmail()));
		}
		for(EmployeesDTO e2:empDto) {
			System.out.println(e2);
		}
		
		
//		//---------------using map-------------------------------------------------------
//		//using stream api maping methods
//		emps.stream().map(new Function<EmployeesDetails, EmployeesDTO>() {
//			@Override
//			public EmployeesDTO apply(EmployeesDetails emps) {
//				return new EmployeesDTO(emps.getId(), emps.getName(), emps.getEmail());
//			}
//		});
//		//--------------------------------------------------------------------------------
		//---------------using map lambda expresion-------------------------------------------------------
		//using stream api maping methods
		emps.stream().map((EmployeesDetails e1) ->
				 new EmployeesDTO(e1.getId(), e1.getName(), e1.getEmail())).forEach((result)->{
					 System.out.println(result);
				 });
		//--------------------------------------------------------------------------------
	}
}

//Emp DTO class which means return information expect sensitive data
class EmployeesDTO{
	private int id;
	private String name;
	private String email;
	private String pass;
	
	//cons
	public EmployeesDTO(int id, String name, String email) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		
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
	
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", email=" + email + ", ]";
	}
	
	
	
}



//pojo class
class EmployeesDetails{
	private int id;
	private String name;
	private String email;
	private String pass;
	
	
	
	//cons
	public EmployeesDetails(int id, String name, String email, String pass) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.pass = pass;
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
	public String getPass() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", email=" + email + ", Pass=" + pass + "]";
	}
	
	
	
}