package com.forEach;

import java.security.KeyStore.Entry;
import java.util.HashMap;
import java.util.Map;


public class MapForEachExample {

	public static void main(String[] args) {
		
		Map<Integer,Person> map=new HashMap<Integer,Person>();
		
		map.put(1,new Person("AA", 10));
		map.put(2,new Person("BB", 20));
		map.put(3,new Person("CC", 30));
		map.put(4,new Person("DD", 40));
		map.put(5,new Person("EE", 50));
		map.put(6,new Person("FF", 60));
		
		System.out.println("------------------------------------------");
		for(java.util.Map.Entry<Integer, Person> entry:map.entrySet()) {
			System.out.println(entry);
		}
		System.out.println("------------------------------------------");
		
		//using with lambda expression 
		map.forEach((k,v)-> {
			System.out.println(k+":"+v);
		});
		
	}
}



















