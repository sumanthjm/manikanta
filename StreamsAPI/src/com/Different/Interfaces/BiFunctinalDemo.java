package com.Different.Interfaces;

import java.util.function.BiFunction;
import java.util.function.Function;

// class BiFunctinalDemo1 implements BiFunction<Integer, Integer, Integer>{
//	@Override
//	public Integer apply(Integer t, Integer u) {
//		return (t+u);
//	}
//}
public class BiFunctinalDemo{
	//Main methods
	public static void main(String[] args) {
		//using object references 
//--------------------------------------------------------------------------------------------
//		BiFunction<Integer, Integer, Integer> bi1=new BiFunctinalDemo1();
//		System.out.println(bi1.apply(50, 76));
//--------------------------------------------------------------------------------------------
		
//--------------------------------------------------------------------------------------------
		//using lambda expression
		BiFunction<Integer, Integer, Integer> bi2=((t,u)->{
			return (t+u);
		});
//		System.out.println(bi2.apply(5, 5));			
//--------------------------------------------------------------------------------------------
		
//--------------------------------------------------------------------------------------------
		//using function interface
		Function<Integer, Integer> function =(n)->n*n;
		Integer square=bi2.andThen(function).apply(10, 20);
		System.out.println(square);
	}
}

















































