package com.Different.Interfaces;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;

//class Biconsumer implements BiConsumer<Integer, Integer>{
//
//	@Override
//	public void accept(Integer t, Integer u) {
//		System.out.println(t+u);
//	}
//	
//}

public class BiConsumerDemo {

	public static void main(String[] args) {
		//using object creation
//		BiConsumer<Integer, Integer> b1=new Biconsumer();
//		b1.accept(20,20);
//		System.out.println("----------------------------");
//		--------------------------------------------------
		
//		using lamda expressions
//		BiConsumer<Integer, Integer> add=( t,  u) ->System.out.println("ADDITION ["+(t+u)+"]");
//		add.accept(90, 10);
//		System.out.println("----------------------------");
//		BiConsumer<Integer, Integer> sub=( t,  u) ->System.out.println("SUBSTRACTION ["+(t-u)+"]");
//		sub.accept(90, 10);
//		System.out.println("----------------------------");
//		BiConsumer<Integer, Integer> mul=( t,  u) ->System.out.println("MULTIPLICATION ["+(t*u)+"]");
//		mul.accept(90, 10);
//		System.out.println("----------------------------");
//		BiConsumer<Integer, Integer> div=( t,  u) ->System.out.println("DIVISION ["+(t/u)+"]");
//		div.accept(90, 10);
//		System.out.println("----------------------------");
//		System.out.println("----------------------------");
//		System.out.println("----------------------------");
		
//		//doing all operation at a time 
//		BiConsumer<Integer, Integer> allOps = add.andThen(sub).andThen(mul).andThen(div);
//		allOps.accept(10, 20);
//		
		
//		using map to print element present in map
		Map<Integer,String> map=new LinkedHashMap<Integer, String>();
		map.put(1, "java");
		map.put(2, "ruby");
		map.put(3, "c#");
		map.put(4, "python");
		map.put(5, "sql");
		
		map.forEach((k,v)->{
			System.out.println(k+" : "+v);
		});
	}
}


